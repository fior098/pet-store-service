package com.example.catsapp_local;

import com.example.catsapp_local.controller.CatController;
import com.example.catsapp_local.dto.CatDTO;
import com.example.catsapp_local.service.CatService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class CatsAppLocalApplicationTests  {

    private MockMvc mockMvc;

    @Mock
    private CatService catService;

    @InjectMocks
    private CatController catController;

    private ObjectMapper objectMapper;

    private CatDTO sampleCat;

    @BeforeEach
    public void setup() {
        objectMapper = new ObjectMapper();
        mockMvc = MockMvcBuilders.standaloneSetup(catController).build();

        sampleCat = new CatDTO();
        sampleCat.setId(1L);
        sampleCat.setName("Barsik");
        sampleCat.setColor("Ginger");
        sampleCat.setAge(3);
        sampleCat.setTailLength(30.5);
        sampleCat.setOwnerId(2L);
    }

    @Test
    public void testCreateCat() throws Exception {
        Mockito.when(catService.saveCat(any(CatDTO.class))).thenReturn(sampleCat);

        mockMvc.perform(post("/cats")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleCat)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Barsik"))
                .andExpect(jsonPath("$.tailLength").value(30.5));
    }

    @Test
    public void testGetCatById() throws Exception {
        Mockito.when(catService.getCatById(1L)).thenReturn(sampleCat);

        mockMvc.perform(get("/cats/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Barsik"))
                .andExpect(jsonPath("$.ownerId").value(2L));
    }

    @Test
    public void testDeleteCat() throws Exception {
        Mockito.doNothing().when(catService).deleteCat(1L);

        mockMvc.perform(delete("/cats/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    public void testGetAllCats() throws Exception {
        List<CatDTO> cats = Arrays.asList(sampleCat);
        Mockito.when(catService.getAllCats()).thenReturn(cats);

        mockMvc.perform(get("/cats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Barsik"));
    }
}