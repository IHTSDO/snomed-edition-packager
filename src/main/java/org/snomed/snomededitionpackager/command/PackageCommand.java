package org.snomed.snomededitionpackager.command;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.snomed.snomededitionpackager.domain.arguments.Arguments;
import org.snomed.snomededitionpackager.domain.command.Command;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;
import org.springframework.shell.standard.ShellOption;

import java.util.HashMap;
import java.util.Map;

@ShellComponent
public class PackageCommand {
	private static final Logger LOGGER = LoggerFactory.getLogger(PackageCommand.class);
	private final PackageHandler packageHandler;

	public PackageCommand(PackageHandler packageHandler) {
		this.packageHandler = packageHandler;
	}

	@ShellMethod(key = "package", value = "Create package by joining/merging given packages.")
	public void createPackage(
			@ShellOption(defaultValue = "*") String shortName,
			@ShellOption(defaultValue = "*") String input,
			@ShellOption(defaultValue = "*") String output,
			@ShellOption(defaultValue = "*") String effectiveTime,
			@ShellOption(defaultValue = "false") String full,
			@ShellOption(defaultValue = "*") String releasePackageInformation,
			@ShellOption(defaultValue = "false") String sort,
			@ShellOption(defaultValue = "*") String readMe,
			@ShellOption(defaultValue = "false") String report,
			@ShellOption(defaultValue = "*") String referenceSetsByType,
			@ShellOption(defaultValue = "*") String packageType,
			@ShellOption(defaultValue = "false") String legacyNaming
	) {
		long start = System.currentTimeMillis();
		LOGGER.info("Creating package... shortName={} input={} output={} effectiveTime={} full={} releasePackageInformation={} sort={} readMe={} report={} referenceSetsByType={} packageType={} legacyNaming={}", shortName, input, output, effectiveTime, full, releasePackageInformation, sort, readMe, report, referenceSetsByType, packageType, legacyNaming);

		Map<String, String> args = new HashMap<>();
		args.put("shortName", shortName);
		args.put("input", input);
		args.put("output", output);
		args.put("effectiveTime", effectiveTime);
		args.put("full", full);
		args.put("releasePackageInformation", releasePackageInformation);
		args.put("sort", sort);
		args.put("readMe", readMe);
		args.put("report", report);
		args.put("referenceSetsByType", referenceSetsByType);
		args.put("packageType", packageType);
		args.put("legacyNaming", legacyNaming);
		boolean success = packageHandler.combine(new Arguments(Command.PACKAGE, args));

		long end = System.currentTimeMillis();
		long total = (end - start) / 1_000;
		if (!success) {
			LOGGER.error("Failed to create package after {} seconds.", total);
		} else {
			LOGGER.info("Package successfully created after {} seconds.", total);
		}
	}
}