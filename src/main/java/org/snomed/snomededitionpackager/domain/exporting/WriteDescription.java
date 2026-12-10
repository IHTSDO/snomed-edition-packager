package org.snomed.snomededitionpackager.domain.exporting;

import org.ihtsdo.otf.naming.PackageType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.snomed.snomededitionpackager.domain.datastore.DataStore;
import org.snomed.snomededitionpackager.domain.rf2.Description;
import org.snomed.snomededitionpackager.domain.rf2.RF2;
import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@Component
public class WriteDescription implements ExportWriter {
	private static final Logger LOGGER = LoggerFactory.getLogger(WriteDescription.class);

	private final DataStore dataStore;

	public WriteDescription(DataStore dataStore) {
		this.dataStore = dataStore;
	}

	@Override
	public boolean write(ExportConfiguration exportConfiguration) {
		if (exportConfiguration == null) {
			return false;
		}

		// Prepare text file(s)
		String rf2Package = exportConfiguration.getRf2Package();
		String shortName = exportConfiguration.getShortName();
		String effectiveTime = exportConfiguration.getEffectiveTime();
		PackageType packageType = exportConfiguration.getPackageType();

		boolean full = exportConfiguration.isFull();
		boolean sort = exportConfiguration.isSort();
		boolean legacyNaming = exportConfiguration.isLegacyNaming();

		Collection<String> languageCodes = legacyNaming
				? dataStore.readDescriptionLanguageCodes() // include dialect in file name
				: Collections.singletonList(null); // omit dialect from file name

		for (String languageCode : languageCodes) {
			if (!writeDescriptionsForLanguage(full, sort, rf2Package, shortName, effectiveTime, packageType, legacyNaming, languageCode)) {
				return false;
			}
		}

		return true;
	}

	@SuppressWarnings("java:S107")
	private boolean writeDescriptionsForLanguage(boolean full, boolean sort, String rf2Package, String shortName, String effectiveTime, PackageType packageType, boolean legacyNaming, String languageCode) {
		Path fullPath = Paths.get(FileNameService.getDescription(rf2Package, RF2.FULL, languageCode, shortName, effectiveTime, packageType, legacyNaming));
		Path snapshotPath = Paths.get(FileNameService.getDescription(rf2Package, RF2.SNAPSHOT, languageCode, shortName, effectiveTime, packageType, legacyNaming));

		if (!createTextFiles(full, fullPath, snapshotPath)) {
			return false;
		}

		return writeDescriptions(full, sort, fullPath, snapshotPath, languageCode);
	}

	private boolean writeDescriptions(boolean full, boolean sort, Path fullPath, Path snapshotPath, String languageCode) {
		// Write to text file(s)
		try (BufferedWriter fullWriter = initBufferedWriter(full, fullPath); BufferedWriter snapshotWriter = initBufferedWriter(snapshotPath)) {
			writeHeader(full, RF2.HEADER_DESCRIPTION, fullPath, snapshotPath);

			for (Map.Entry<String, Set<Description>> entrySet : dataStore.readDescriptions(sort).entrySet()) {
				Set<Description> value = entrySet.getValue();
				// Write latest to Snapshot
				Description latest = value.iterator().next();
				boolean matchLanguageCode = languageCode == null || Objects.equals(latest.getLanguageCode(), languageCode);
				if (matchLanguageCode) {
					snapshotWriter.write(latest.toRF2() + RF2.LINE_ENDING);
				}

				if (full) {
					// Sort effectiveTime in ascending order
					List<Description> descriptions = sortByEffectiveTime(sort, value);

					// Write everything to Full
					for (Description description : descriptions) {
						matchLanguageCode = languageCode == null || Objects.equals(description.getLanguageCode(), languageCode);
						if (matchLanguageCode) {
							fullWriter.write(description.toRF2() + RF2.LINE_ENDING);
						}
					}
				}
			}
		} catch (Exception e) {
			LOGGER.error("Failed to write to Description file.", e);
			return false;
		}

		return true;
	}

	private List<Description> sortByEffectiveTime(boolean sort, Set<Description> value) {
		List<Description> descriptions = new ArrayList<>(value);
		if (sort) {
			Collections.reverse(descriptions);
		}

		return descriptions;
	}
}