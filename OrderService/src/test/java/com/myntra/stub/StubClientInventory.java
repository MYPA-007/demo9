package com.myntra.stub;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class StubClientInventory {
    // Stubs inventory call for a given SKU and quantity
    public void stubInventoryCall(String skuCode, Integer quantity) {
        stubFor(get(urlEqualTo("/api/inventory?skuCode=" + skuCode + "&quantity=" + quantity))
                .willReturn(aResponse()
                        .withStatus(202) // 202 Accepted status
                        .withHeader("Content-Type", "application/json")
                        .withBody("true") // Response body as string
                )
        );
    }
}
