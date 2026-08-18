package com.fintech.financials

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CustomerFinancialsApiApplication

fun main(args: Array<String>) {
	runApplication<CustomerFinancialsApiApplication>(*args)
}
