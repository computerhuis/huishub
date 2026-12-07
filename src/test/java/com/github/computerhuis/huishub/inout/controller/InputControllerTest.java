package com.github.computerhuis.huishub.inout.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;

import com.github.computerhuis.huishub.inout.InputWizardType;
import com.github.computerhuis.huishub.inout.helper.WriterDigidromenLeergeld;

class InputControllerTest {

    private final WriterDigidromenLeergeld writer = mock(WriterDigidromenLeergeld.class);
    private final InputController controller = new InputController(writer);

    @Test
    void importDeduplicatesSerialNumbersAndReportsExistingEquipment() {
        when(writer.notExist("LAPTOP-1")).thenReturn(true);
        when(writer.notExist("LAPTOP-2")).thenReturn(false);
        var model = new ExtendedModelMap();

        assertEquals("inuit/invoeren.html", controller.importToDatabase(
                InputWizardType.DIGIDROMEN_LEERGELD,
                List.of(" LAPTOP-1 ", "LAPTOP-1", "LAPTOP-2"),
                model));

        var expected = new LinkedHashMap<String, Boolean>();
        expected.put("LAPTOP-1", true);
        expected.put("LAPTOP-2", false);
        assertEquals(expected, model.getAttribute("results"));
        verify(writer).write("LAPTOP-1");
    }
}
