package com.github.computerhuis.huishub.inout.controller;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.github.computerhuis.huishub.inout.InputWizardType;
import com.github.computerhuis.huishub.inout.helper.ReaderDigidromenLeergeld;
import com.github.computerhuis.huishub.inout.helper.WriterDigidromenLeergeld;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping("/inuit")
@RequiredArgsConstructor
public class InputController {

    private final WriterDigidromenLeergeld writerDigidromenLeergeld;

    @GetMapping("/invoeren")
    public String invoeren(final Model model) {
        model.addAttribute("importTypes", InputWizardType.values());
        return "inuit/invoeren.html";
    }

    @PostMapping("/invoeren/preview")
    public String preview(
            @RequestParam final InputWizardType importType,
            @RequestParam final MultipartFile file,
            final Model model) {
        model.addAttribute("importTypes", InputWizardType.values());
        model.addAttribute("importType", importType);

        if (file.isEmpty()) {
            model.addAttribute("uploadError", "Selecteer een bestand om in te laden.");
            return "inuit/invoeren.html";
        }
        if (importType != InputWizardType.DIGIDROMEN_LEERGELD) {
            model.addAttribute("uploadError", "Deze bestandsindeling wordt nog niet ondersteund.");
            return "inuit/invoeren.html";
        }

        try (var inputStream = file.getInputStream()) {
            final List<String> serialNumbers = ReaderDigidromenLeergeld.read(inputStream).stream()
                    .map(String::trim)
                    .filter(serialNumber -> !serialNumber.isEmpty())
                    .distinct()
                    .toList();
            if (serialNumbers.isEmpty()) {
                model.addAttribute("uploadError", "Het bestand bevat geen serienummers.");
                return "inuit/invoeren.html";
            }
            model.addAttribute("serialNumbers", serialNumbers);
            model.addAttribute("step", "preview");
        } catch (IOException e) {
            log.warn("Could not read the Digidromen Leergeld import file", e);
            model.addAttribute("uploadError", "Het bestand kon niet worden ingelezen.");
        }
        return "inuit/invoeren.html";
    }

    @PostMapping("/invoeren/import")
    public String importToDatabase(
            @RequestParam final InputWizardType importType,
            @RequestParam(required = false) final List<String> serialNumbers,
            final Model model) {
        model.addAttribute("importTypes", InputWizardType.values());
        model.addAttribute("importType", importType);

        if (importType != InputWizardType.DIGIDROMEN_LEERGELD || serialNumbers == null || serialNumbers.isEmpty()) {
            model.addAttribute("uploadError", "Er zijn geen geldige serienummers om te importeren.");
            return "inuit/invoeren.html";
        }

        final Map<String, Boolean> results = new LinkedHashMap<>();
        for (final String value : serialNumbers) {
            final String serialNumber = value.trim();
            if (!serialNumber.isEmpty()) {
                results.putIfAbsent(serialNumber, null);
            }
        }

        if (results.isEmpty()) {
            model.addAttribute("uploadError", "Er zijn geen geldige serienummers om te importeren.");
            return "inuit/invoeren.html";
        }

        results.replaceAll((serialNumber, ignored) -> {
            if (!writerDigidromenLeergeld.notExist(serialNumber)) {
                return false;
            }
            try {
                writerDigidromenLeergeld.write(serialNumber);
                return true;
            } catch (RuntimeException e) {
                log.warn("Could not import serial number {}", serialNumber, e);
                return null;
            }
        });
        model.addAttribute("results", results);
        model.addAttribute("step", "result");
        return "inuit/invoeren.html";
    }
}
