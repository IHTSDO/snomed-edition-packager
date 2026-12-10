package org.snomed.snomededitionpackager.domain.exporting;

import org.ihtsdo.otf.naming.PackageType;
import org.junit.jupiter.api.Test;

import org.snomed.snomededitionpackager.IntegrationTest;
import org.snomed.snomededitionpackager.domain.rf2.RF2;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileNameServiceTest extends IntegrationTest {
	private static final String SHORT_NAME = "MVN";
	private static final String EFFECTIVE_TIME = "20250101";
	private static final String LANGUAGE_CODE = "en";
	private static final String PACKAGE_TYPE_TAG = "(Edition|Extension|Derivative)?";

	@Test
	void fileNames_ShouldBeRecognised_WhenGivenConcept() {
		// Full
		String fullFileName = isolateFileName(FileNameService.getConcept(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(fullFileName, RF2.FULL));
		assertEquals("sct2_Concept_Full_MVN_20250101.txt", fullFileName);

		// Snapshot
		String snapshotFileName = isolateFileName(FileNameService.getConcept(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(snapshotFileName, RF2.SNAPSHOT));
		assertEquals("sct2_Concept_Snapshot_MVN_20250101.txt", snapshotFileName);
	}

	@Test
	void fileNames_ShouldBeRecognised_WhenGivenDescription() {
		// Full
		String fullFileName = isolateFileName(FileNameService.getDescription(RF2.FULL, LANGUAGE_CODE, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(fullFileName, RF2.FULL));
		assertEquals("sct2_Description_Full-en_MVN_20250101.txt", fullFileName);

		// Snapshot
		String snapshotFileName = isolateFileName(FileNameService.getDescription(RF2.SNAPSHOT, LANGUAGE_CODE, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(snapshotFileName, RF2.SNAPSHOT));
		assertEquals("sct2_Description_Snapshot-en_MVN_20250101.txt", snapshotFileName);
	}

	@Test
	void fileNames_ShouldBeRecognised_WhenGivenIdentifier() {
		// Full
		String fullFileName = isolateFileName(FileNameService.getIdentifier(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(fullFileName, RF2.FULL));
		assertEquals("sct2_Identifier_Full_MVN_20250101.txt", fullFileName);

		// Snapshot
		String snapshotFileName = isolateFileName(FileNameService.getIdentifier(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(snapshotFileName, RF2.SNAPSHOT));
		assertEquals("sct2_Identifier_Snapshot_MVN_20250101.txt", snapshotFileName);
	}

	@Test
	void fileNames_ShouldBeRecognised_WhenGivenRelationship() {
		// Full
		String fullFileName = isolateFileName(FileNameService.getRelationship(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(fullFileName, RF2.FULL));
		assertEquals("sct2_Relationship_Full_MVN_20250101.txt", fullFileName);

		// Snapshot
		String snapshotFileName = isolateFileName(FileNameService.getRelationship(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(snapshotFileName, RF2.SNAPSHOT));
		assertEquals("sct2_Relationship_Snapshot_MVN_20250101.txt", snapshotFileName);
	}

	@Test
	void fileNames_ShouldBeRecognised_WhenGivenConcreteRelationship() {
		// Full
		String fullFileName = isolateFileName(FileNameService.getConcreteRelationship(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(fullFileName, RF2.FULL));
		assertEquals("sct2_RelationshipConcreteValues_Full_MVN_20250101.txt", fullFileName);

		// Snapshot
		String snapshotFileName = isolateFileName(FileNameService.getConcreteRelationship(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(snapshotFileName, RF2.SNAPSHOT));
		assertEquals("sct2_RelationshipConcreteValues_Snapshot_MVN_20250101.txt", snapshotFileName);
	}

	@Test
	void fileNames_ShouldBeRecognised_WhenGivenAxiom() {
		// Full
		String fullFileName = isolateFileName(FileNameService.getAxiom(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(fullFileName, RF2.FULL));
		assertEquals("sct2_sRefset_OWLExpressionFull_MVN_20250101.txt", fullFileName);

		// Snapshot
		String snapshotFileName = isolateFileName(FileNameService.getAxiom(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(snapshotFileName, RF2.SNAPSHOT));
		assertEquals("sct2_sRefset_OWLExpressionSnapshot_MVN_20250101.txt", snapshotFileName);
	}

	@Test
	void fileNames_ShouldBeRecognised_WhenGivenStatedRelationship() {
		// Full
		String fullFileName = isolateFileName(FileNameService.getStatedRelationship(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(fullFileName, RF2.FULL));
		assertEquals("sct2_StatedRelationship_Full_MVN_20250101.txt", fullFileName);

		// Snapshot
		String snapshotFileName = isolateFileName(FileNameService.getStatedRelationship(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(snapshotFileName, RF2.SNAPSHOT));
		assertEquals("sct2_StatedRelationship_Snapshot_MVN_20250101.txt", snapshotFileName);
	}

	@Test
	void fileNames_ShouldBeRecognised_WhenGivenTextDefinitions() {
		// Full
		String fullFileName = isolateFileName(FileNameService.getTextDefinition(RF2.FULL, LANGUAGE_CODE, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(fullFileName, RF2.FULL));
		assertEquals("sct2_TextDefinition_Full-en_MVN_20250101.txt", fullFileName);

		// Snapshot
		String snapshotFileName = isolateFileName(FileNameService.getTextDefinition(RF2.SNAPSHOT, LANGUAGE_CODE, SHORT_NAME, EFFECTIVE_TIME));
		assertTrue(recognise(snapshotFileName, RF2.SNAPSHOT));
		assertEquals("sct2_TextDefinition_Snapshot-en_MVN_20250101.txt", snapshotFileName);
	}

	@Test
	void fileNames_ShouldBeRecognised_WhenGivenReferenceSets() {
		// Cache file name
		cacheFileName("LANGUAGE", "Refset/Language/der2_cRefset_Language-nl");
		cacheFileName("LANGUAGES", "Refset/Language/der2_cRefset_Language-fr-be-gp");
		cacheFileName("ASSOCIATION", "Refset/Content/der2_cRefset_Association");

		// Language
		String fullFileName = isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, "LANGUAGE"));
		assertEquals("der2_cRefset_LanguageFull-nl_MVN_20250101.txt", fullFileName);
		String snapshotFileName = isolateFileName(fileNameService.getReferenceSet(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, "LANGUAGE"));
		assertEquals("der2_cRefset_LanguageSnapshot-nl_MVN_20250101.txt", snapshotFileName);

		// Languages
		fullFileName = isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, "LANGUAGES"));
		assertEquals("der2_cRefset_LanguageFull-fr-be-gp_MVN_20250101.txt", fullFileName);
		snapshotFileName = isolateFileName(fileNameService.getReferenceSet(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, "LANGUAGES"));
		assertEquals("der2_cRefset_LanguageSnapshot-fr-be-gp_MVN_20250101.txt", snapshotFileName);

		// Association
		fullFileName = isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, "ASSOCIATION"));
		assertEquals("der2_cRefset_AssociationFull_MVN_20250101.txt", fullFileName);
		snapshotFileName = isolateFileName(fileNameService.getReferenceSet(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, "ASSOCIATION"));
		assertEquals("der2_cRefset_AssociationSnapshot_MVN_20250101.txt", snapshotFileName);
	}

	@Test
	void removeDerivativePrefix_ShouldDoExpected_WhenGivenSeveral() {
		// given
		List<String> input = List.of(
				"fileName",
				"Snapshot/Refset/Map/der2_sRefset_XXXXSimpleMapSnapshot_XX_20250930",
				"Snapshot/Refset/Map/der2_sRefset_XXXXSimpleMapSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_scsRefset_XXXXComponentAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_scsRefset_XXXXComponentAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Terminology/sct2_StatedRelationship_XXXXSnapshot_XX_20250930",
				"Snapshot/Terminology/sct2_StatedRelationship_XXXXSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_cissccRefset_XXXXMRCMAttributeDomainSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_cissccRefset_XXXXMRCMAttributeDomainSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sssssssRefset_XXXXMRCMDomainSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sssssssRefset_XXXXMRCMDomainSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_ssccRefset_XXXXMRCMAttributeRangeSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_ssccRefset_XXXXMRCMAttributeRangeSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sscsRefset_MemberAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sscsRefset_MemberAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Terminology/sct2_TextDefinition_XXXXSnapshot-en_XX_20250930",
				"Snapshot/Terminology/sct2_TextDefinition_XXXXSnapshot-en_XX_20250930",
				"Snapshot/Terminology/sct2_Identifier_XXXXSnapshot_XX_20250930",
				"Snapshot/Terminology/sct2_Identifier_XXXXSnapshot_XX_20250930",
				"Snapshot/Terminology/sct2_RelationshipConcreteValues_XXXXSnapshot_XX_20250930",
				"Snapshot/Terminology/sct2_RelationshipConcreteValues_XXXXSnapshot_XX_20250930",
				"Snapshot/Refset/Content/der2_cRefset_XXXXAssociationReferenceSnapshot_XX_20250930",
				"Snapshot/Refset/Content/der2_cRefset_XXXXAssociationReferenceSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sscsRefset_XXXXMemberAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sscsRefset_XXXXMemberAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_cRefset_XXXXMRCMModuleScopeSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_cRefset_XXXXMRCMModuleScopeSnapshot_XX_20250930",
				"Snapshot/Terminology/sct2_Identifier_Snapshot_XX_20250930",
				"Snapshot/Terminology/sct2_Identifier_Snapshot_XX_20250930",
				"Snapshot/Refset/Content/der2_cRefset_XXXXAttributeValueSnapshot_XX_20250930",
				"Snapshot/Refset/Content/der2_cRefset_XXXXAttributeValueSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_ciRefset_XXXXDescriptionTypeSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_ciRefset_XXXXDescriptionTypeSnapshot_XX_20250930"
		);

		List<String> output = List.of(
				"fileName",
				"Snapshot/Refset/Map/der2_sRefset_SimpleMapSnapshot_XX_20250930",
				"Snapshot/Refset/Map/der2_sRefset_SimpleMapSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_scsRefset_ComponentAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_scsRefset_ComponentAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Terminology/sct2_StatedRelationship_Snapshot_XX_20250930",
				"Snapshot/Terminology/sct2_StatedRelationship_Snapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_cissccRefset_MRCMAttributeDomainSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_cissccRefset_MRCMAttributeDomainSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sssssssRefset_MRCMDomainSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sssssssRefset_MRCMDomainSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_ssccRefset_MRCMAttributeRangeSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_ssccRefset_MRCMAttributeRangeSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sscsRefset_MemberAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sscsRefset_MemberAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Terminology/sct2_TextDefinition_Snapshot-en_XX_20250930",
				"Snapshot/Terminology/sct2_TextDefinition_Snapshot-en_XX_20250930",
				"Snapshot/Terminology/sct2_Identifier_Snapshot_XX_20250930",
				"Snapshot/Terminology/sct2_Identifier_Snapshot_XX_20250930",
				"Snapshot/Terminology/sct2_RelationshipConcreteValues_Snapshot_XX_20250930",
				"Snapshot/Terminology/sct2_RelationshipConcreteValues_Snapshot_XX_20250930",
				"Snapshot/Refset/Content/der2_cRefset_AssociationReferenceSnapshot_XX_20250930",
				"Snapshot/Refset/Content/der2_cRefset_AssociationReferenceSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sscsRefset_MemberAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_sscsRefset_MemberAnnotationStringValueSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_cRefset_MRCMModuleScopeSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_cRefset_MRCMModuleScopeSnapshot_XX_20250930",
				"Snapshot/Terminology/sct2_Identifier_Snapshot_XX_20250930",
				"Snapshot/Terminology/sct2_Identifier_Snapshot_XX_20250930",
				"Snapshot/Refset/Content/der2_cRefset_AttributeValueSnapshot_XX_20250930",
				"Snapshot/Refset/Content/der2_cRefset_AttributeValueSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_ciRefset_DescriptionTypeSnapshot_XX_20250930",
				"Snapshot/Refset/Metadata/der2_ciRefset_DescriptionTypeSnapshot_XX_20250930"
		);

		// when
		for (int i = 0; i < input.size(); i++) {
			// then
			assertEquals(output.get(i), FileNameService.removeDerivativePrefix(input.get(i)));
		}
	}

	@Test
	void fileNames_ShouldIncludePackageTypeTag_WhenPackageTypeProvided() {
		cacheFileName("LANGUAGE", "Refset/Language/der2_cRefset_Language-xx");
		cacheFileName("LANGUAGES", "Refset/Language/der2_cRefset_Language-xx-yy");
		cacheFileName("ASSOCIATION", "Refset/Content/der2_cRefset_Association");

		for (PackageType packageType : PackageType.values()) {
			String tag = packageType.getTag();

			// Concepts
			assertEquals("sct2_Concept" + tag + "_Full_MVN_20260101.txt", isolateFileName(FileNameService.getConcept(RF2.FULL, SHORT_NAME, "20260101", packageType)));
			assertEquals("sct2_Concept" + tag + "_Snapshot_MVN_20260101.txt", isolateFileName(FileNameService.getConcept(RF2.SNAPSHOT, SHORT_NAME, "20260101", packageType)));

			// Descriptions
			assertEquals("sct2_Description" + tag + "_Full-en_MVN_20260101.txt", isolateFileName(FileNameService.getDescription(RF2.FULL, LANGUAGE_CODE, SHORT_NAME, "20260101", packageType)));
			assertEquals("sct2_Description" + tag + "_Snapshot-en_MVN_20260101.txt", isolateFileName(FileNameService.getDescription(RF2.SNAPSHOT, LANGUAGE_CODE, SHORT_NAME, "20260101", packageType)));

			// Text definitions
			assertEquals("sct2_TextDefinition" + tag + "_Full-en_MVN_20260101.txt", isolateFileName(FileNameService.getTextDefinition(RF2.FULL, LANGUAGE_CODE, SHORT_NAME, "20260101", packageType)));

			// Identifiers
			assertEquals("sct2_Identifier" + tag + "_Full_MVN_20260101.txt", isolateFileName(FileNameService.getIdentifier(RF2.FULL, SHORT_NAME, "20260101", packageType)));

			// Relationships
			assertEquals("sct2_Relationship" + tag + "_Full_MVN_20260101.txt", isolateFileName(FileNameService.getRelationship(RF2.FULL, SHORT_NAME, "20260101", packageType)));
			assertEquals("sct2_StatedRelationship" + tag + "_Full_MVN_20260101.txt", isolateFileName(FileNameService.getStatedRelationship(RF2.FULL, SHORT_NAME, "20260101", packageType)));
			assertEquals("sct2_RelationshipConcreteValues" + tag + "_Full_MVN_20260101.txt", isolateFileName(FileNameService.getConcreteRelationship(RF2.FULL, SHORT_NAME, "20260101", packageType)));

			// Axioms
			assertEquals("sct2_sRefset" + tag + "_OWLExpressionFull_MVN_20260101.txt", isolateFileName(FileNameService.getAxiom(RF2.FULL, SHORT_NAME, "20260101", packageType)));

			// Reference sets
			assertEquals("der2_cRefset" + tag + "_LanguageFull-xx_MVN_20260101.txt", isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, "20260101", "LANGUAGE", packageType)));
			assertEquals("der2_cRefset" + tag + "_LanguageSnapshot-xx_MVN_20260101.txt", isolateFileName(fileNameService.getReferenceSet(RF2.SNAPSHOT, SHORT_NAME, "20260101", "LANGUAGE", packageType)));
			assertEquals("der2_cRefset" + tag + "_LanguageFull-xx-yy_MVN_20260101.txt", isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, "20260101", "LANGUAGES", packageType)));
			assertEquals("der2_cRefset" + tag + "_AssociationFull_MVN_20260101.txt", isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, "20260101", "ASSOCIATION", packageType)));
		}
	}

	@Test
	void description_ShouldOmitDialect_WhenNewNamingConvention() {
		assertEquals("sct2_DescriptionEdition_Full_MVN_20260101.txt", isolateFileName(FileNameService.getDescription(RF2.FULL, LANGUAGE_CODE, SHORT_NAME, "20260101", PackageType.EDITION, false)));
		assertEquals("sct2_DescriptionEdition_Snapshot_MVN_20260101.txt", isolateFileName(FileNameService.getDescription(RF2.SNAPSHOT, LANGUAGE_CODE, SHORT_NAME, "20260101", PackageType.EDITION, false)));

		assertEquals("sct2_TextDefinitionEdition_Full_MVN_20260101.txt", isolateFileName(FileNameService.getTextDefinition(RF2.FULL, LANGUAGE_CODE, SHORT_NAME, "20260101", PackageType.EDITION, false)));
		assertEquals("sct2_TextDefinitionEdition_Snapshot_MVN_20260101.txt", isolateFileName(FileNameService.getTextDefinition(RF2.SNAPSHOT, LANGUAGE_CODE, SHORT_NAME, "20260101", PackageType.EDITION, false)));
	}

	@Test
	void fileNames_ShouldNotIncludeTag_WhenPackageTypeIsNull() {
		// Concepts
		assertEquals("sct2_Concept_Full_MVN_20260101.txt", isolateFileName(FileNameService.getConcept(RF2.FULL, SHORT_NAME, "20260101", (PackageType) null)));
		assertEquals("sct2_Concept_Snapshot_MVN_20260101.txt", isolateFileName(FileNameService.getConcept(RF2.SNAPSHOT, SHORT_NAME, "20260101", (PackageType) null)));

		// Descriptions
		assertEquals("sct2_Description_Full-en_MVN_20260101.txt", isolateFileName(FileNameService.getDescription(RF2.FULL, LANGUAGE_CODE, SHORT_NAME, "20260101", (PackageType) null)));
		assertEquals("sct2_Description_Snapshot-en_MVN_20260101.txt", isolateFileName(FileNameService.getDescription(RF2.SNAPSHOT, LANGUAGE_CODE, SHORT_NAME, "20260101", (PackageType) null)));

		// Text definitions
		assertEquals("sct2_TextDefinition_Full-en_MVN_20260101.txt", isolateFileName(FileNameService.getTextDefinition(RF2.FULL, LANGUAGE_CODE, SHORT_NAME, "20260101", (PackageType) null)));

		// Identifiers
		assertEquals("sct2_Identifier_Full_MVN_20260101.txt", isolateFileName(FileNameService.getIdentifier(RF2.FULL, SHORT_NAME, "20260101", (PackageType) null)));

		// Relationships
		assertEquals("sct2_Relationship_Full_MVN_20260101.txt", isolateFileName(FileNameService.getRelationship(RF2.FULL, SHORT_NAME, "20260101", (PackageType) null)));
		assertEquals("sct2_StatedRelationship_Full_MVN_20260101.txt", isolateFileName(FileNameService.getStatedRelationship(RF2.FULL, SHORT_NAME, "20260101", (PackageType) null)));
		assertEquals("sct2_RelationshipConcreteValues_Full_MVN_20260101.txt", isolateFileName(FileNameService.getConcreteRelationship(RF2.FULL, SHORT_NAME, "20260101", (PackageType) null)));

		// Axioms
		assertEquals("sct2_sRefset_OWLExpressionFull_MVN_20260101.txt", isolateFileName(FileNameService.getAxiom(RF2.FULL, SHORT_NAME, "20260101", (PackageType) null)));

		// Reference sets
		cacheFileName("LANGUAGE", "Refset/Language/der2_cRefset_Language-xx");
		cacheFileName("LANGUAGES", "Refset/Language/der2_cRefset_Language-xx-yy");
		cacheFileName("ASSOCIATION", "Refset/Content/der2_cRefset_Association");

		assertEquals("der2_cRefset_LanguageFull-xx_MVN_20260101.txt", isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, "20260101", "LANGUAGE", (PackageType) null)));
		assertEquals("der2_cRefset_LanguageSnapshot-xx_MVN_20260101.txt", isolateFileName(fileNameService.getReferenceSet(RF2.SNAPSHOT, SHORT_NAME, "20260101", "LANGUAGE", (PackageType) null)));
		assertEquals("der2_cRefset_LanguageFull-xx-yy_MVN_20260101.txt", isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, "20260101", "LANGUAGES", (PackageType) null)));
		assertEquals("der2_cRefset_AssociationFull_MVN_20260101.txt", isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, "20260101", "ASSOCIATION", (PackageType) null)));
	}

	@Test
	void removePackageTypeTag_ShouldStripTag_WhenTagPresent() {
		for (PackageType packageType : PackageType.values()) {
			String tag = packageType.getTag();

			// Concepts
			assertEquals("Terminology/sct2_Concept_Full", FileNameService.removePackageTypeTag("Terminology/sct2_Concept" + tag + "_Full"));
			assertEquals("Terminology/sct2_Concept_Snapshot", FileNameService.removePackageTypeTag("Terminology/sct2_Concept" + tag + "_Snapshot"));

			// Descriptions
			assertEquals("Terminology/sct2_Description_Full-xx", FileNameService.removePackageTypeTag("Terminology/sct2_Description" + tag + "_Full-xx"));
			assertEquals("Terminology/sct2_Description_Snapshot-xx", FileNameService.removePackageTypeTag("Terminology/sct2_Description" + tag + "_Snapshot-xx"));

			// Text definitions
			assertEquals("Terminology/sct2_TextDefinition_Full-xx", FileNameService.removePackageTypeTag("Terminology/sct2_TextDefinition" + tag + "_Full-xx"));

			// Identifiers
			assertEquals("Terminology/sct2_Identifier_Full", FileNameService.removePackageTypeTag("Terminology/sct2_Identifier" + tag + "_Full"));

			// Relationships
			assertEquals("Terminology/sct2_Relationship_Full", FileNameService.removePackageTypeTag("Terminology/sct2_Relationship" + tag + "_Full"));
			assertEquals("Terminology/sct2_StatedRelationship_Full", FileNameService.removePackageTypeTag("Terminology/sct2_StatedRelationship" + tag + "_Full"));
			assertEquals("Terminology/sct2_RelationshipConcreteValues_Full", FileNameService.removePackageTypeTag("Terminology/sct2_RelationshipConcreteValues" + tag + "_Full"));

			// Axioms
			assertEquals("Terminology/sct2_sRefset_OWLExpressionFull", FileNameService.removePackageTypeTag("Terminology/sct2_sRefset" + tag + "_OWLExpressionFull"));

			// Reference sets
			assertEquals("Refset/Language/der2_cRefset_Language-xx", FileNameService.removePackageTypeTag("Refset/Language/der2_cRefset" + tag + "_Language-xx"));
			assertEquals("Refset/Language/der2_cRefset_Language-xx-yy", FileNameService.removePackageTypeTag("Refset/Language/der2_cRefset" + tag + "_Language-xx-yy"));
			assertEquals("Refset/Content/der2_cRefset_Association", FileNameService.removePackageTypeTag("Refset/Content/der2_cRefset" + tag + "_Association"));
		}
	}

	@Test
	void removePackageTypeTag_ShouldReturnUnchanged_WhenNoTagPresent() {
		// Concepts
		assertEquals("Terminology/sct2_Concept_Full", FileNameService.removePackageTypeTag("Terminology/sct2_Concept_Full"));
		assertEquals("Terminology/sct2_Concept_Snapshot", FileNameService.removePackageTypeTag("Terminology/sct2_Concept_Snapshot"));

		// Descriptions
		assertEquals("Terminology/sct2_Description_Full-xx", FileNameService.removePackageTypeTag("Terminology/sct2_Description_Full-xx"));
		assertEquals("Terminology/sct2_Description_Snapshot-xx", FileNameService.removePackageTypeTag("Terminology/sct2_Description_Snapshot-xx"));

		// Text definitions
		assertEquals("Terminology/sct2_TextDefinition_Full-xx", FileNameService.removePackageTypeTag("Terminology/sct2_TextDefinition_Full-xx"));

		// Identifiers
		assertEquals("Terminology/sct2_Identifier_Full", FileNameService.removePackageTypeTag("Terminology/sct2_Identifier_Full"));

		// Relationships
		assertEquals("Terminology/sct2_Relationship_Full", FileNameService.removePackageTypeTag("Terminology/sct2_Relationship_Full"));
		assertEquals("Terminology/sct2_StatedRelationship_Full", FileNameService.removePackageTypeTag("Terminology/sct2_StatedRelationship_Full"));
		assertEquals("Terminology/sct2_RelationshipConcreteValues_Full", FileNameService.removePackageTypeTag("Terminology/sct2_RelationshipConcreteValues_Full"));

		// Axioms
		assertEquals("Terminology/sct2_sRefset_OWLExpressionFull", FileNameService.removePackageTypeTag("Terminology/sct2_sRefset_OWLExpressionFull"));

		// Reference sets
		assertEquals("Refset/Language/der2_cRefset_Language-xx", FileNameService.removePackageTypeTag("Refset/Language/der2_cRefset_Language-xx"));
		assertEquals("Refset/Language/der2_cRefset_Language-xx-yy", FileNameService.removePackageTypeTag("Refset/Language/der2_cRefset_Language-xx-yy"));
		assertEquals("Refset/Content/der2_cRefset_Association", FileNameService.removePackageTypeTag("Refset/Content/der2_cRefset_Association"));

		// Edge cases
		assertNull(FileNameService.removePackageTypeTag(null));
		assertEquals("", FileNameService.removePackageTypeTag(""));
	}

	@Test
	void insertPackageTypeTag_ShouldAddTag_WhenPackageTypeProvided() {
		for (PackageType packageType : PackageType.values()) {
			String tag = packageType.getTag();

			// Concepts
			assertEquals("Terminology/sct2_Concept" + tag + "_Full", FileNameService.insertPackageTypeTag("Terminology/sct2_Concept_Full", packageType));
			assertEquals("Terminology/sct2_Concept" + tag + "_Snapshot", FileNameService.insertPackageTypeTag("Terminology/sct2_Concept_Snapshot", packageType));

			// Descriptions
			assertEquals("Terminology/sct2_Description" + tag + "_Full-xx", FileNameService.insertPackageTypeTag("Terminology/sct2_Description_Full-xx", packageType));
			assertEquals("Terminology/sct2_Description" + tag + "_Snapshot-xx", FileNameService.insertPackageTypeTag("Terminology/sct2_Description_Snapshot-xx", packageType));

			// Text definitions
			assertEquals("Terminology/sct2_TextDefinition" + tag + "_Full-xx", FileNameService.insertPackageTypeTag("Terminology/sct2_TextDefinition_Full-xx", packageType));

			// Identifiers
			assertEquals("Terminology/sct2_Identifier" + tag + "_Full", FileNameService.insertPackageTypeTag("Terminology/sct2_Identifier_Full", packageType));

			// Relationships
			assertEquals("Terminology/sct2_Relationship" + tag + "_Full", FileNameService.insertPackageTypeTag("Terminology/sct2_Relationship_Full", packageType));
			assertEquals("Terminology/sct2_StatedRelationship" + tag + "_Full", FileNameService.insertPackageTypeTag("Terminology/sct2_StatedRelationship_Full", packageType));
			assertEquals("Terminology/sct2_RelationshipConcreteValues" + tag + "_Full", FileNameService.insertPackageTypeTag("Terminology/sct2_RelationshipConcreteValues_Full", packageType));

			// Axioms
			assertEquals("Terminology/sct2_sRefset" + tag + "_OWLExpressionFull", FileNameService.insertPackageTypeTag("Terminology/sct2_sRefset_OWLExpressionFull", packageType));

			// Reference sets
			assertEquals("Refset/Language/der2_cRefset" + tag + "_Language-xx", FileNameService.insertPackageTypeTag("Refset/Language/der2_cRefset_Language-xx", packageType));
			assertEquals("Refset/Language/der2_cRefset" + tag + "_Language-xx-yy", FileNameService.insertPackageTypeTag("Refset/Language/der2_cRefset_Language-xx-yy", packageType));
			assertEquals("Refset/Content/der2_cRefset" + tag + "_Association", FileNameService.insertPackageTypeTag("Refset/Content/der2_cRefset_Association", packageType));
		}
	}

	@Test
	void insertPackageTypeTag_ShouldReturnUnchanged_WhenPackageTypeIsNull() {
		// Concepts
		assertEquals("Terminology/sct2_Concept_Full", FileNameService.insertPackageTypeTag("Terminology/sct2_Concept_Full", null));
		assertEquals("Terminology/sct2_Concept_Snapshot", FileNameService.insertPackageTypeTag("Terminology/sct2_Concept_Snapshot", null));

		// Descriptions
		assertEquals("Terminology/sct2_Description_Full-xx", FileNameService.insertPackageTypeTag("Terminology/sct2_Description_Full-xx", null));
		assertEquals("Terminology/sct2_Description_Snapshot-xx", FileNameService.insertPackageTypeTag("Terminology/sct2_Description_Snapshot-xx", null));

		// Text definitions
		assertEquals("Terminology/sct2_TextDefinition_Full-xx", FileNameService.insertPackageTypeTag("Terminology/sct2_TextDefinition_Full-xx", null));

		// Identifiers
		assertEquals("Terminology/sct2_Identifier_Full", FileNameService.insertPackageTypeTag("Terminology/sct2_Identifier_Full", null));

		// Relationships
		assertEquals("Terminology/sct2_Relationship_Full", FileNameService.insertPackageTypeTag("Terminology/sct2_Relationship_Full", null));
		assertEquals("Terminology/sct2_StatedRelationship_Full", FileNameService.insertPackageTypeTag("Terminology/sct2_StatedRelationship_Full", null));
		assertEquals("Terminology/sct2_RelationshipConcreteValues_Full", FileNameService.insertPackageTypeTag("Terminology/sct2_RelationshipConcreteValues_Full", null));

		// Axioms
		assertEquals("Terminology/sct2_sRefset_OWLExpressionFull", FileNameService.insertPackageTypeTag("Terminology/sct2_sRefset_OWLExpressionFull", null));

		// Reference sets
		assertEquals("Refset/Language/der2_cRefset_Language-xx", FileNameService.insertPackageTypeTag("Refset/Language/der2_cRefset_Language-xx", null));
		assertEquals("Refset/Language/der2_cRefset_Language-xx-yy", FileNameService.insertPackageTypeTag("Refset/Language/der2_cRefset_Language-xx-yy", null));
		assertEquals("Refset/Content/der2_cRefset_Association", FileNameService.insertPackageTypeTag("Refset/Content/der2_cRefset_Association", null));

		// Edge cases
		assertNull(FileNameService.insertPackageTypeTag(null, null));
	}

	@Test
	void applyCurrentConventionRenames_ShouldRenameWithinReferenceSetPath() {
		cacheFileName("ASSOCIATION_REF", "Refset/Content/der2_cRefset_AssociationReference");
		cacheFileName("SIMPLE_REFSET", "Refset/Content/der2_cRefset_SimpleRefset");
		cacheFileName("EXTENDED_ASSOC", "Refset/Content/der2_cRefset_ExtendedAssociationReference");

		for (PackageType packageType : PackageType.values()) {
			String tag = packageType.getTag();

			// getReferenceSet produces the legacy sub-type name regardless of PackageType
			assertEquals("der2_cRefset" + tag + "_AssociationReferenceFull_MVN_20260101.txt",
					isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, "20260101", "ASSOCIATION_REF", packageType)));

			// applyCurrentConventionRenames on the result performs the rename
			assertEquals("der2_cRefset" + tag + "_AssociationFull_MVN_20260101.txt",
					isolateFileName(FileNameService.applyCurrentConventionRenames(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, "20260101", "ASSOCIATION_REF", packageType))));
			assertEquals("der2_cRefset" + tag + "_SimpleFull_MVN_20260101.txt",
					isolateFileName(FileNameService.applyCurrentConventionRenames(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, "20260101", "SIMPLE_REFSET", packageType))));
			assertEquals("der2_cRefset" + tag + "_ExtendedAssociationFull_MVN_20260101.txt",
					isolateFileName(FileNameService.applyCurrentConventionRenames(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, "20260101", "EXTENDED_ASSOC", packageType))));
		}
	}

	@Test
	void applyLegacyConventionRenames_ShouldRename() {
		assertEquals("Refset/Content/der2_cRefset_AssociationReferenceFull_INT_20270101", FileNameService.applyLegacyConventionRenames("Refset/Content/der2_cRefset_AssociationFull_INT_20270101"));
		assertEquals("Refset/Content/der2_cRefset_AssociationReferenceSnapshot_INT_20270101", FileNameService.applyLegacyConventionRenames("Refset/Content/der2_cRefset_AssociationSnapshot_INT_20270101"));
		assertEquals("Refset/Content/der2_cRefset_SimpleRefsetFull_INT_20270101", FileNameService.applyLegacyConventionRenames("Refset/Content/der2_cRefset_SimpleFull_INT_20270101"));
		assertEquals("Refset/Content/der2_cRefsetEdition_AssociationReferenceFull_INT_20270101", FileNameService.applyLegacyConventionRenames("Refset/Content/der2_cRefsetEdition_AssociationFull_INT_20270101"));
		assertEquals("Refset/Content/der2_cRefsetEdition_SimpleRefsetFull_INT_20270101", FileNameService.applyLegacyConventionRenames("Refset/Content/der2_cRefsetEdition_SimpleFull_INT_20270101"));
		assertNull(FileNameService.applyLegacyConventionRenames(null));
	}

	@Test
	void applyLegacyConventionRenames_ShouldNotRename_WhenAlreadyLegacy() {
		assertEquals("Refset/Content/der2_cRefset_AssociationReferenceFull_INT_20270101", FileNameService.applyLegacyConventionRenames("Refset/Content/der2_cRefset_AssociationReferenceFull_INT_20270101"));
		assertEquals("Refset/Content/der2_cRefset_SimpleRefsetFull_INT_20270101", FileNameService.applyLegacyConventionRenames("Refset/Content/der2_cRefset_SimpleRefsetFull_INT_20270101"));
	}

	@Test
	void applyLegacyConventionRenames_ShouldNotRename_WhenSimilarButDifferentName() {
		assertEquals("Refset/Content/der2_cRefset_ExtendedAssociationFull_INT_20270101", FileNameService.applyLegacyConventionRenames("Refset/Content/der2_cRefset_ExtendedAssociationFull_INT_20270101"));
		assertEquals("Refset/Content/der2_cRefset_SimpleMapFull_INT_20270101", FileNameService.applyLegacyConventionRenames("Refset/Content/der2_cRefset_SimpleMapFull_INT_20270101"));
	}

	@Test
	void applyCurrentConventionRenames_ShouldRename() {
		assertEquals("Refset/Content/der2_cRefsetEdition_Association", FileNameService.applyCurrentConventionRenames("Refset/Content/der2_cRefsetEdition_AssociationReference"));
		assertEquals("Refset/Content/der2_cRefsetEdition_Simple", FileNameService.applyCurrentConventionRenames("Refset/Content/der2_cRefsetEdition_SimpleRefset"));
		assertEquals("Snapshot/Refset/Content/der2_cRefsetEdition_AssociationFull_INT_20270101", FileNameService.applyCurrentConventionRenames("Snapshot/Refset/Content/der2_cRefsetEdition_AssociationReferenceFull_INT_20270101"));
		assertEquals("Snapshot/Refset/Content/der2_cRefsetEdition_SimpleFull_INT_20270101", FileNameService.applyCurrentConventionRenames("Snapshot/Refset/Content/der2_cRefsetEdition_SimpleRefsetFull_INT_20270101"));
		assertNull(FileNameService.applyCurrentConventionRenames(null));
	}

	@Test
	void replaceReferenceSetNameWithReferenceSetType_ShouldReplaceName() {
		// given
		String input = "Refset/Content/der2_cRefset_Association";
		String output = "Refset/Content/der2_cRefset_12345";

		// when
		String result = FileNameService.replaceReferenceSetNameWithReferenceSetType(input, "12345");

		// then
		assertEquals(output, result);
	}

	@Test
	void fileNames_ShouldBeRecognised_WhenPackageTypeTagPresent() {
		cacheFileName("LANGUAGE", "Refset/Language/der2_cRefset_Language-en");
		cacheFileName("ASSOCIATION", "Refset/Content/der2_cRefset_Association");

		for (PackageType packageType : PackageType.values()) {
			// Concept
			assertTrue(recognise(isolateFileName(FileNameService.getConcept(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.FULL));
			assertTrue(recognise(isolateFileName(FileNameService.getConcept(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.SNAPSHOT));

			// Description
			assertTrue(recognise(isolateFileName(FileNameService.getDescription(RF2.FULL, LANGUAGE_CODE, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.FULL));
			assertTrue(recognise(isolateFileName(FileNameService.getDescription(RF2.SNAPSHOT, LANGUAGE_CODE, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.SNAPSHOT));

			// TextDefinition
			assertTrue(recognise(isolateFileName(FileNameService.getTextDefinition(RF2.FULL, LANGUAGE_CODE, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.FULL));
			assertTrue(recognise(isolateFileName(FileNameService.getTextDefinition(RF2.SNAPSHOT, LANGUAGE_CODE, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.SNAPSHOT));

			// Identifier
			assertTrue(recognise(isolateFileName(FileNameService.getIdentifier(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.FULL));
			assertTrue(recognise(isolateFileName(FileNameService.getIdentifier(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.SNAPSHOT));

			// Relationship
			assertTrue(recognise(isolateFileName(FileNameService.getRelationship(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.FULL));
			assertTrue(recognise(isolateFileName(FileNameService.getRelationship(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.SNAPSHOT));

			// StatedRelationship
			assertTrue(recognise(isolateFileName(FileNameService.getStatedRelationship(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.FULL));
			assertTrue(recognise(isolateFileName(FileNameService.getStatedRelationship(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.SNAPSHOT));

			// ConcreteRelationship
			assertTrue(recognise(isolateFileName(FileNameService.getConcreteRelationship(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.FULL));
			assertTrue(recognise(isolateFileName(FileNameService.getConcreteRelationship(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.SNAPSHOT));

			// Axiom
			assertTrue(recognise(isolateFileName(FileNameService.getAxiom(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.FULL));
			assertTrue(recognise(isolateFileName(FileNameService.getAxiom(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, packageType)), RF2.SNAPSHOT));

			// Reference sets
			assertTrue(recognise(isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, "LANGUAGE", packageType)), RF2.FULL));
			assertTrue(recognise(isolateFileName(fileNameService.getReferenceSet(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, "LANGUAGE", packageType)), RF2.SNAPSHOT));
			assertTrue(recognise(isolateFileName(fileNameService.getReferenceSet(RF2.FULL, SHORT_NAME, EFFECTIVE_TIME, "ASSOCIATION", packageType)), RF2.FULL));
			assertTrue(recognise(isolateFileName(fileNameService.getReferenceSet(RF2.SNAPSHOT, SHORT_NAME, EFFECTIVE_TIME, "ASSOCIATION", packageType)), RF2.SNAPSHOT));
		}
	}

	// Adapted from Snomed Boot
	// https://github.com/IHTSDO/snomed-boot/blob/develop/src/main/java/org/ihtsdo/otf/snomedboot/ReleaseImporter.java#L457 (collectReleaseFile)
	private boolean recognise(String fileName, String fileType) {
		boolean concept = fileName.matches("x?(sct|rel)2_Concept" + PACKAGE_TYPE_TAG + "_[^_]*" + fileType + "_.*");
		boolean description = fileName.matches("x?(sct|rel)2_Description" + PACKAGE_TYPE_TAG + "_[^_]*" + fileType + "(-[a-zA-Z\\-]*)?_.*");
		boolean textDefinition = fileName.matches("x?(sct|rel)2_TextDefinition" + PACKAGE_TYPE_TAG + "_[^_]*" + fileType + "(-[a-zA-Z\\-]*)?_.*");
		boolean relationship = fileName.matches("x?(sct|rel)2_Relationship" + PACKAGE_TYPE_TAG + "_[^_]*" + fileType + "_.*");
		boolean concreteRelationship = fileName.matches("x?(sct|rel)2_RelationshipConcreteValues" + PACKAGE_TYPE_TAG + "_[^_]*" + fileType + "_.*");
		boolean statedRelationship = fileName.matches("x?(sct|rel)2_StatedRelationship" + PACKAGE_TYPE_TAG + "_[^_]*" + fileType + "_.*");
		boolean identifier = fileName.matches("x?(sct|rel)2_Identifier" + PACKAGE_TYPE_TAG + "_[^_]*" + fileType + "_.*");
		boolean axiom = fileName.matches("x?(sct|rel)2_sRefset" + PACKAGE_TYPE_TAG + "_.*OWL.*[^_]*" + fileType + "_.*");
		boolean refset = fileName.matches("x?(der|rel)2_[sci]*Refset" + PACKAGE_TYPE_TAG + "_[^_]*" + fileType + "(-[a-zA-Z\\-]*)?_.*");

		return concept || description || textDefinition || relationship || concreteRelationship || statedRelationship || identifier || axiom || refset;
	}

	private String isolateFileName(String input) {
		String[] split = input.split("/");
		return split[split.length - 1];
	}
}