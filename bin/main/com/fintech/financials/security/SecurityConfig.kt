package com.fintech.financials.security

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.invoke
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter

@Configuration
class SecurityConfig(
	@Value("\${security.api-key}") private val apiKey: String
) {

	@Bean
	fun filterChain(http: HttpSecurity): SecurityFilterChain {
		http {
			csrf { disable() }
			sessionManagement { sessionCreationPolicy = SessionCreationPolicy.STATELESS }
			authorizeHttpRequests {
				authorize("/actuator/health", permitAll)
				authorize(anyRequest, authenticated)
			}
			addFilterBefore<UsernamePasswordAuthenticationFilter>(ApiKeyAuthFilter(apiKey))
		}
		return http.build()
	}
}
