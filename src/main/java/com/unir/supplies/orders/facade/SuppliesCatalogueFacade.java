package com.unir.supplies.orders.facade;

import com.unir.supplies.orders.exception.BadSupplyModificationException;
import com.unir.supplies.orders.exception.InternalErrorException;
import com.unir.supplies.orders.exception.SupplyNotFoundException;
import com.unir.supplies.orders.facade.model.SupplyDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class SuppliesCatalogueFacade {

    private final WebClient.Builder webClientBuilder;
    @Value("${suppliesCatalogue.url}")
    private String suppliesCatalogueUrl;

    public SupplyDto getSupply(Integer supplyId) {
        try {
            return webClientBuilder.build()
                    .get()
                    .uri(suppliesCatalogueUrl + "/supplies/{id}", supplyId)
                    .retrieve()
                    .bodyToMono(SupplyDto.class)
                    .block();
        } catch (WebClientResponseException.NotFound e) {
            throw new SupplyNotFoundException("Supply with ID " + supplyId + " not found", e);
        } catch (WebClientResponseException.InternalServerError e) {
            throw new InternalErrorException("An exception occurred fetching supply with ID " + supplyId, e);
        }
    }

    public void updateSupplyStock(Integer supplyId, Integer stock) {
        try {
            webClientBuilder.build().patch()
                    .uri(suppliesCatalogueUrl + "/supplies/{id}", supplyId)
                    .bodyValue(Map.of("stock", stock))
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
        } catch (WebClientResponseException.NotFound e) {
            throw new SupplyNotFoundException("Supply with ID " + supplyId + " not found", e);
        } catch (WebClientResponseException.BadRequest e) {
            throw new BadSupplyModificationException("Bad request when updating stock for supply with ID " + supplyId, e);
        } catch (WebClientResponseException.InternalServerError e) {
            throw new InternalErrorException("An exception occurred fetching supply with ID " + supplyId, e);
        }
    }

}
