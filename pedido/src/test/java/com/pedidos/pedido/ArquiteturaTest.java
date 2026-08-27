package com.pedidos.pedido;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

class ArquiteturaTest {

    private final JavaClasses classes = new ClassFileImporter()
            .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
            .importPackages("com.pedidos.pedido");

    @Test
    void deveRespeitarCamadasDeCleanArchitecture() {
        layeredArchitecture()
                .consideringOnlyDependenciesInLayers()
                .layer("Presentation").definedBy("com.pedidos.pedido.presentation..")
                .layer("Application").definedBy("com.pedidos.pedido.application..")
                .layer("Domain").definedBy("com.pedidos.pedido.domain..")
                .layer("Infrastructure").definedBy("com.pedidos.pedido.infrastructure..")

                .whereLayer("Presentation").mayNotBeAccessedByAnyLayer()
                .whereLayer("Application").mayOnlyBeAccessedByLayers("Presentation", "Infrastructure")
                .whereLayer("Domain").mayOnlyBeAccessedByLayers("Presentation", "Application", "Infrastructure")
                .whereLayer("Infrastructure").mayNotBeAccessedByAnyLayer()

                .check(classes);
    }

    @Test
    void domainNaoDeveDependerDeFramework() {
        noClasses()
                .that().resideInAPackage("com.pedidos.pedido.domain..")
                .should().dependOnClassesThat().resideInAnyPackage(
                        "org.springframework..", "jakarta.persistence..", "org.hibernate..")
                .check(classes);
    }
}