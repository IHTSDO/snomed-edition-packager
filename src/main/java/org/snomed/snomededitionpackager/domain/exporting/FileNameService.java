package org.snomed.snomededitionpackager.domain.exporting;

import org.ihtsdo.otf.naming.PackageType;
import org.snomed.snomededitionpackager.domain.datastore.DataStore;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class FileNameService {
	public static final String RELEASE_PACKAGE_INFORMATION_JSON = "release_package_information.json";

	private final DataStore dataStore;

	public FileNameService(DataStore dataStore) {
		this.dataStore = dataStore;
	}

	public static String getAxiom(String rf2PackageName, String type, String shortName, String effectiveTime) {
		return getAxiom(rf2PackageName, type, shortName, effectiveTime, null);
	}

	public static String getAxiom(String rf2PackageName, String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/%s/Terminology/sct2_sRefset%s_OWLExpression%s_%s_%s.txt", rf2PackageName, type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getAxiom(String type, String shortName, String effectiveTime) {
		return getAxiom(type, shortName, effectiveTime, (PackageType) null);
	}

	public static String getAxiom(String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/Terminology/sct2_sRefset%s_OWLExpression%s_%s_%s.txt", type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getConcept(String rf2PackageName, String type, String shortName, String effectiveTime) {
		return getConcept(rf2PackageName, type, shortName, effectiveTime, null);
	}

	public static String getConcept(String rf2PackageName, String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/%s/Terminology/sct2_Concept%s_%s_%s_%s.txt", rf2PackageName, type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getConcept(String type, String shortName, String effectiveTime) {
		return getConcept(type, shortName, effectiveTime, (PackageType) null);
	}

	public static String getConcept(String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/Terminology/sct2_Concept%s_%s_%s_%s.txt", type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getConcreteRelationship(String rf2PackageName, String type, String shortName, String effectiveTime) {
		return getConcreteRelationship(rf2PackageName, type, shortName, effectiveTime, null);
	}

	public static String getConcreteRelationship(String rf2PackageName, String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/%s/Terminology/sct2_RelationshipConcreteValues%s_%s_%s_%s.txt", rf2PackageName, type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getConcreteRelationship(String type, String shortName, String effectiveTime) {
		return getConcreteRelationship(type, shortName, effectiveTime, (PackageType) null);
	}

	public static String getConcreteRelationship(String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/Terminology/sct2_RelationshipConcreteValues%s_%s_%s_%s.txt", type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getDescription(String rf2PackageName, String type, String languageCode, String shortName, String effectiveTime) {
		return getDescription(rf2PackageName, type, languageCode, shortName, effectiveTime, null);
	}

	public static String getDescription(String rf2PackageName, String type, String languageCode, String shortName, String effectiveTime, PackageType packageType) {
		return getDescription(rf2PackageName, type, languageCode, shortName, effectiveTime, packageType, true);
	}

	public static String getDescription(String rf2PackageName, String type, String languageCode, String shortName, String effectiveTime, PackageType packageType, boolean legacyNaming) {
		if (legacyNaming) {
			return String.format("%s/%s/Terminology/sct2_Description%s_%s-%s_%s_%s.txt", rf2PackageName, type, tag(packageType), type, languageCode, shortName, effectiveTime);
		} else {
			return String.format("%s/%s/Terminology/sct2_Description%s_%s_%s_%s.txt", rf2PackageName, type, tag(packageType), type, shortName, effectiveTime);
		}
	}

	public static String getDescription(String type, String languageCode, String shortName, String effectiveTime) {
		return getDescription(type, languageCode, shortName, effectiveTime, (PackageType) null);
	}

	public static String getDescription(String type, String languageCode, String shortName, String effectiveTime, PackageType packageType) {
		return getDescription(type, languageCode, shortName, effectiveTime, packageType, true);
	}

	public static String getDescription(String type, String languageCode, String shortName, String effectiveTime, PackageType packageType, boolean legacyNaming) {
		if (legacyNaming) {
			return String.format("%s/Terminology/sct2_Description%s_%s-%s_%s_%s.txt", type, tag(packageType), type, languageCode, shortName, effectiveTime);
		} else {
			return String.format("%s/Terminology/sct2_Description%s_%s_%s_%s.txt", type, tag(packageType), type, shortName, effectiveTime);
		}
	}

	public static String getIdentifier(String rf2PackageName, String type, String shortName, String effectiveTime) {
		return getIdentifier(rf2PackageName, type, shortName, effectiveTime, null);
	}

	public static String getIdentifier(String rf2PackageName, String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/%s/Terminology/sct2_Identifier%s_%s_%s_%s.txt", rf2PackageName, type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getIdentifier(String type, String shortName, String effectiveTime) {
		return getIdentifier(type, shortName, effectiveTime, (PackageType) null);
	}

	public static String getIdentifier(String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/Terminology/sct2_Identifier%s_%s_%s_%s.txt", type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getRelationship(String rf2PackageName, String type, String shortName, String effectiveTime) {
		return getRelationship(rf2PackageName, type, shortName, effectiveTime, null);
	}

	public static String getRelationship(String rf2PackageName, String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/%s/Terminology/sct2_Relationship%s_%s_%s_%s.txt", rf2PackageName, type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getRelationship(String type, String shortName, String effectiveTime) {
		return getRelationship(type, shortName, effectiveTime, (PackageType) null);
	}

	public static String getRelationship(String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/Terminology/sct2_Relationship%s_%s_%s_%s.txt", type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getStatedRelationship(String rf2PackageName, String type, String shortName, String effectiveTime) {
		return getStatedRelationship(rf2PackageName, type, shortName, effectiveTime, null);
	}

	public static String getStatedRelationship(String rf2PackageName, String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/%s/Terminology/sct2_StatedRelationship%s_%s_%s_%s.txt", rf2PackageName, type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getStatedRelationship(String type, String shortName, String effectiveTime) {
		return getStatedRelationship(type, shortName, effectiveTime, (PackageType) null);
	}

	public static String getStatedRelationship(String type, String shortName, String effectiveTime, PackageType packageType) {
		return String.format("%s/Terminology/sct2_StatedRelationship%s_%s_%s_%s.txt", type, tag(packageType), type, shortName, effectiveTime);
	}

	public static String getTextDefinition(String rf2PackageName, String type, String languageCode, String shortName, String effectiveTime) {
		return getTextDefinition(rf2PackageName, type, languageCode, shortName, effectiveTime, null);
	}

	public static String getTextDefinition(String rf2PackageName, String type, String languageCode, String shortName, String effectiveTime, PackageType packageType) {
		return getTextDefinition(rf2PackageName, type, languageCode, shortName, effectiveTime, packageType, true);
	}

	public static String getTextDefinition(String rf2PackageName, String type, String languageCode, String shortName, String effectiveTime, PackageType packageType, boolean legacyNaming) {
		if (legacyNaming) {
			return String.format("%s/%s/Terminology/sct2_TextDefinition%s_%s-%s_%s_%s.txt", rf2PackageName, type, tag(packageType), type, languageCode, shortName, effectiveTime);
		} else {
			return String.format("%s/%s/Terminology/sct2_TextDefinition%s_%s_%s_%s.txt", rf2PackageName, type, tag(packageType), type, shortName, effectiveTime);
		}
	}

	public static String getTextDefinition(String type, String languageCode, String shortName, String effectiveTime) {
		return getTextDefinition(type, languageCode, shortName, effectiveTime, (PackageType) null);
	}

	public static String getTextDefinition(String type, String languageCode, String shortName, String effectiveTime, PackageType packageType) {
		return getTextDefinition(type, languageCode, shortName, effectiveTime, packageType, true);
	}

	public static String getTextDefinition(String type, String languageCode, String shortName, String effectiveTime, PackageType packageType, boolean legacyNaming) {
		if (legacyNaming) {
			return String.format("%s/Terminology/sct2_TextDefinition%s_%s-%s_%s_%s.txt", type, tag(packageType), type, languageCode, shortName, effectiveTime);
		} else {
			return String.format("%s/Terminology/sct2_TextDefinition%s_%s_%s_%s.txt", type, tag(packageType), type, shortName, effectiveTime);
		}
	}

	public static String getReadme(String rf2PackageName, String effectiveTime) {
		return rf2PackageName + "/" + "Readme_en_" + effectiveTime + ".txt";
	}

	public static String getReleasePackageInformation(String rf2PackageName) {
		return rf2PackageName + "/" + RELEASE_PACKAGE_INFORMATION_JSON;
	}

	public static String removeType(String input) {
		input = input.replace("Full", "");
		input = input.replace("Snapshot", "");

		return input;
	}

	public static String removeLeadingSlashes(String input, int numberToKeep) {
		if (input.lastIndexOf("/") == -1) {
			return input;
		}

		List<String> segments = Arrays.asList(input.split("/"));

		int total = segments.size();
		int start = Math.max(total - numberToKeep, 0);

		input = String.join("/", segments.subList(start, total));
		if (input.startsWith("/")) {
			input = input.replaceFirst("/", "");
		}

		return input;
	}

	public static String removeShortNameEffectiveTime(String input) {
		int lastUnderscore = input.lastIndexOf('_');
		if (lastUnderscore == -1) {
			return input;
		}

		int secondLastUnderscore = input.lastIndexOf('_', lastUnderscore - 1);
		if (secondLastUnderscore == -1) {
			return input;
		}

		return input.substring(0, secondLastUnderscore);
	}

	// Names are computed from input files and therefore cached
	public String getReferenceSet(String rf2PackageName, String type, String shortName, String effectiveTime, String refsetId) {
		return getReferenceSet(rf2PackageName, type, shortName, effectiveTime, refsetId, null);
	}

	public String getReferenceSet(String rf2PackageName, String type, String shortName, String effectiveTime, String refsetId, PackageType packageType) {
		String fileName = dataStore.getFileName(refsetId);
		if (fileName == null) {
			return null;
		}

		fileName = insertPackageTypeTag(fileName, packageType);
		boolean isLanguageReferenceSet = fileName.contains("-");
		if (isLanguageReferenceSet) {
			String[] split = fileName.split("-");
			StringBuilder stringBuilder = new StringBuilder();
			stringBuilder.append(rf2PackageName).append("/").append(type).append("/").append(split[0]).append(type);
			for (int i = 1; i < split.length; i++) {
				stringBuilder.append("-").append(split[i]);
			}
			stringBuilder.append("_").append(shortName).append("_").append(effectiveTime).append(".txt");
			return stringBuilder.toString();
		}

		return rf2PackageName + "/" + type + "/" + fileName + type + "_" + shortName + "_" + effectiveTime + ".txt";
	}

	// Names are computed from input files and therefore cached
	public String getReferenceSet(String type, String shortName, String effectiveTime, String refsetId) {
		return getReferenceSet(type, shortName, effectiveTime, refsetId, (PackageType) null);
	}

	public String getReferenceSet(String type, String shortName, String effectiveTime, String refsetId, PackageType packageType) {
		String fileName = dataStore.getFileName(refsetId);
		if (fileName == null) {
			return null;
		}

		fileName = insertPackageTypeTag(fileName, packageType);
		boolean isLanguageReferenceSet = fileName.contains("-");
		if (isLanguageReferenceSet) {
			String[] split = fileName.split("-");
			StringBuilder stringBuilder = new StringBuilder();
			stringBuilder.append("/").append(type).append("/").append(split[0]).append(type);
			for (int i = 1; i < split.length; i++) {
				stringBuilder.append("-").append(split[i]);
			}
			stringBuilder.append("_").append(shortName).append("_").append(effectiveTime).append(".txt");
			return stringBuilder.toString();
		}

		return type + "/" + fileName + type + "_" + shortName + "_" + effectiveTime + ".txt";
	}

	public static String applyCurrentConventionRenames(String input) {
		if (input == null) {
			return null;
		}

		input = input.replace("AssociationReference", "Association");
		input = input.replace("SimpleRefset", "Simple");

		return input;
	}

	public static String applyLegacyConventionRenames(String input) {
		if (input == null) {
			return null;
		}

		input = input.replaceAll("_Association(Full|Snapshot|Delta)", "_AssociationReference$1");
		input = input.replaceAll("_Simple(Full|Snapshot|Delta)", "_SimpleRefset$1");

		return input;
	}

	// e.g. der2_sRefset_XXXXSimpleMapSnapshot_XX_20250930 => der2_sRefset_SimpleMapSnapshot_XX_20250930
	public static String removeDerivativePrefix(String input) {
		if (input == null || input.isEmpty()) {
			return null;
		}

		String[] inputBySlash = input.split("/");
		String[] inputByUnderscore = inputBySlash[inputBySlash.length - 1].split("_");
		if (inputByUnderscore.length == 1) {
			return input;
		}

		String thirdUnderscore = inputByUnderscore[2];
		int index = -1;
		for (int i = 0; i < thirdUnderscore.length(); i++) {
			if (Character.isLowerCase(thirdUnderscore.charAt(i))) {
				break;
			}

			if (mrcmIsNextWord(thirdUnderscore, i)) {
				index = index + 1;
				break;
			}

			index = i;
		}

		inputByUnderscore[2] = thirdUnderscore.substring(index);
		inputBySlash[inputBySlash.length - 1] = String.join("_", inputByUnderscore);

		return String.join("/", inputBySlash);
	}

	// e.g. Terminology/sct2_ConceptEdition_Full_INT_20260101.txt => Terminology/sct2_Concept_Full_INT_20260101.txt
	public static String removePackageTypeTag(String input) {
		if (input == null || input.isEmpty()) {
			return input;
		}

		String[] bySlash = input.split("/");
		String lastSegment = bySlash[bySlash.length - 1];
		String[] byUnderscore = lastSegment.split("_", 3);
		if (byUnderscore.length < 2) {
			return input;
		}

		String contentType = byUnderscore[1];
		for (PackageType tag : PackageType.values()) {
			if (contentType.endsWith(tag.getTag())) {
				byUnderscore[1] = contentType.substring(0, contentType.length() - tag.getTag().length());
				bySlash[bySlash.length - 1] = String.join("_", byUnderscore);

				return String.join("/", bySlash);
			}
		}

		return input;
	}

	// e.g. Terminology/sct2_Concept_Full_INT_20260101.txt + Edition => Terminology/sct2_ConceptEdition_Full_INT_20260101.txt
	public static String insertPackageTypeTag(String input, PackageType packageType) {
		if (packageType == null || input == null || input.isEmpty()) {
			return input;
		}

		String[] bySlash = input.split("/");
		String lastSegment = bySlash[bySlash.length - 1];
		String[] byUnderscore = lastSegment.split("_", 3);
		if (byUnderscore.length < 2) {
			return input;
		}

		byUnderscore[1] = byUnderscore[1] + packageType.getTag();
		bySlash[bySlash.length - 1] = String.join("_", byUnderscore);
		return String.join("/", bySlash);
	}

	// e.g. Refset/Content/der2_cRefset_AssociationReference => Refset/Content/der2_cRefset_900000000000527005
	public static String replaceReferenceSetNameWithReferenceSetType(String referenceSetName, String referenceSetType) {
		if (referenceSetName == null || referenceSetName.isEmpty() || referenceSetType == null || referenceSetType.isEmpty()) {
			return null;
		}

		String[] split = referenceSetName.split("_");
		if (split.length == 1) {
			return referenceSetName;
		}

		split[split.length - 1] = referenceSetType;
		return String.join("_", split);
	}

	private static boolean mrcmIsNextWord(String thirdUnderscore, int startIndex) {
		return thirdUnderscore.startsWith("MRCM", startIndex);
	}

	private static String tag(PackageType packageType) {
		return packageType != null ? packageType.getTag() : "";
	}
}
