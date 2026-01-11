package org.sabouss.bank_account_service.service;

import org.sabouss.bank_account_service.dto.BankAccountRequestDTO;
import org.sabouss.bank_account_service.dto.BankAccountResponseDTO;
import org.sabouss.bank_account_service.entities.BankAccount;

public interface AccountService {
     BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountRequestDTO);

    BankAccountResponseDTO updateAccount(String id, BankAccountRequestDTO bankAccountDTO);
}
