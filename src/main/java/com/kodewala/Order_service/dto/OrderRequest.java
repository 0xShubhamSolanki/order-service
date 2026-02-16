package com.kodewala.Order_service.dto;

import jakarta.validation.constraints.*;

public class OrderRequest {

    @NotBlank
    private String status;

    @NotBlank
    private String itemName;

    @NotNull
    @Positive
    private Double price;

    @NotNull
    @Positive
    private Integer qty;

    private String description;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Integer getQty() {
		return qty;
	}

	public void setQty(Integer qty) {
		this.qty = qty;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}