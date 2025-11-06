package org.example.service;

import org.example.model.AcaoCorretiva;
import org.example.repository.AcaoCorretivaRepository;
import org.example.repository.AcaoCorretivaRepositoryImpl;

import java.sql.SQLException;

public class AcaoCorretivaServiceImpl implements AcaoCorretivaService {

    AcaoCorretivaRepository repository = new AcaoCorretivaRepositoryImpl();
    FalhaService falhaService = new FalhaServiceImpl();

    @Override
    public AcaoCorretiva registrarConclusaoDeAcao(AcaoCorretiva acao) throws SQLException {
        if(falhaService.buscarFalhasCriticasAbertas().isEmpty()){
            throw new RuntimeException();
        }

        

        return repository.registrarConclusaoDeAcao(acao);
    }
}
