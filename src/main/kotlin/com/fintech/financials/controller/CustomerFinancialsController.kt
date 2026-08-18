package com.fintech.financials.controller

import com.fintech.financials.dto.CustomerFinancialsRequest
import com.fintech.financials.dto.CustomerFinancialsResponse
import com.fintech.financials.service.CustomerFinancialsService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/customer-financials")
class CustomerFinancialsController(
	private val service: CustomerFinancialsService
) {

	@PostMapping
	fun getFinancials(
		@Valid @RequestBody request: CustomerFinancialsRequest
	): ResponseEntity<CustomerFinancialsResponse> {
		val response = service.getFinancials(request)
		return ResponseEntity.ok(response)
	}
}
