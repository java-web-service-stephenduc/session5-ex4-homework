package com.re.btth.controller;

import com.re.btth.entity.Product;
import com.re.btth.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
class ProductControllerIT {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void putExistingProductShouldReturn200AndUpdateAllFields() throws Exception {
        Product product = productRepository.saveAndFlush(new Product(null, "Old name", "100", 1));

        mockMvc.perform(put("/api/v1/products/{id}", product.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"New name","price":"200","stock":5}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(product.getId().intValue()))
                .andExpect(jsonPath("$.data.name").value("New name"))
                .andExpect(jsonPath("$.data.price").value("200"))
                .andExpect(jsonPath("$.data.stock").value(5));

        Product updated = productRepository.findById(product.getId()).orElseThrow();
        assertThat(updated.getName()).isEqualTo("New name");
        assertThat(updated.getPrice()).isEqualTo("200");
        assertThat(updated.getStock()).isEqualTo(5);
    }

    @Test
    void putMissingProductShouldReturn404() throws Exception {
        mockMvc.perform(put("/api/v1/products/{id}", 999L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"New name","price":"200","stock":5}
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    void patchPriceShouldReturn200AndUpdateDatabase() throws Exception {
        Product product = productRepository.saveAndFlush(new Product(null, "Book", "100", 3));

        mockMvc.perform(patch("/api/v1/products/{id}", product.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"price":"250"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(product.getId().intValue()))
                .andExpect(jsonPath("$.data.price").value("250"));

        Product updated = productRepository.findById(product.getId()).orElseThrow();
        assertThat(updated.getPrice()).isEqualTo("250");
        assertThat(updated.getName()).isEqualTo("Book");
        assertThat(updated.getStock()).isEqualTo(3);
    }

    @Test
    void deleteExistingProductShouldReturn204AndThenGetShouldReturn404() throws Exception {
        Product product = productRepository.saveAndFlush(new Product(null, "Delete me", "10", 2));

        mockMvc.perform(delete("/api/v1/products/{id}", product.getId()))
                .andExpect(status().isNoContent());

        assertThat(productRepository.existsById(product.getId())).isFalse();

        mockMvc.perform(get("/api/v1/products/{id}", product.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteMissingProductShouldReturn404() throws Exception {
        mockMvc.perform(delete("/api/v1/products/{id}", 999L))
                .andExpect(status().isNotFound());
    }
}



