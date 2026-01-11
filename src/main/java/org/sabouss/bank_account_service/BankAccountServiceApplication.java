package org.sabouss.bank_account_service;

import jakarta.persistence.Entity;
import org.sabouss.bank_account_service.entities.BankAccount;
import org.sabouss.bank_account_service.entities.Customer;
import org.sabouss.bank_account_service.enums.AccountType;
import org.sabouss.bank_account_service.repositories.BankAccountRepository;
import org.sabouss.bank_account_service.repositories.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;




import java.util.Date;
import java.util.UUID;
import java.util.stream.Stream;

import static graphql.introspection.IntrospectionQueryBuilder.build;

@SpringBootApplication
public class BankAccountServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankAccountServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(BankAccountRepository bankAccountRepository, CustomerRepository customerRepository){
		return args -> {
			Stream.of("sabouss","tatak","khtk").forEach(c->{
				Customer customer= Customer.builder()
						.name(c)
						.build();
				customerRepository.save(customer);
			});
			customerRepository.findAll().forEach(customer -> {
				for (int i = 0; i < 10; i++) {
					BankAccount bankAccount= BankAccount.builder()
							.id(UUID.randomUUID().toString())
							.createdAt(new Date())
							.balance(Math.random()*9000)
							.currency("MAD")
							.type(Math.random()>0.5? AccountType.CURRENT_ACCOUNT:AccountType.SAVING_ACCOUNT)
							.customer(customer)
							.build();
					bankAccountRepository.save(bankAccount);
				}
			});


		};
	}

}
