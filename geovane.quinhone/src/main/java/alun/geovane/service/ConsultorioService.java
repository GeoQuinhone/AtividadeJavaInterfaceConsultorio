package alun.geovane.service;

import alun.geovane.model.Consulta;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ConsultorioService {
    private final File arquivo = new File("Prontuarios.txt");

    public void salvar(Consulta consulta) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Prontuarios.txt", true))) {
            writer.write(formatarConsulta(consulta));
            writer.newLine();
            writer.write("------------------------------");
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String formatarConsulta(Consulta consulta) {
        return "Paciente: " + consulta.getPaciente().getNome() + ", CPF: " + consulta.getPaciente().getCpf() + "\n" +
                "Médico: " + consulta.getMedico().getNome() + ", Especialidade: " + consulta.getMedico().getEspecialidade() + "\n" +
                "Data: " + consulta.getDataConsulta() + "\n" +
                "Diagnóstico: " + consulta.getDiagnostico() + "\n" +
                "Prescrição: " + consulta.getPrescricao();
    }

    public String listar() {
        List<String> linhas = new ArrayList<>();
        try {
            return Files.readString(Paths.get("Prontuarios.txt"));
        } catch (IOException e) {
            e.printStackTrace();
            return "Erro ao ler prontuários.";
        }
    }
}