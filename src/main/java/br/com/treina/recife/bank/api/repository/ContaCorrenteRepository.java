package br.com.treina.recife.bank.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.treina.recife.bank.api.model.ContaCorrente;

public interface ContaCorrenteRepository extends JpaRepository<ContaCorrente, Long> {

    List<ContaCorrente> findByConta_Titular_Id(Long idTitular);

    List<ContaCorrente> findByLimiteChequeEspecialGreaterThanEqual(Double limiteChequeEspecial);
    
}
