package alun.geovane.gui;

import alun.geovane.model.*;
import alun.geovane.service.ConsultorioService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ConsultorioGui extends JFrame implements GuiUtil {
    private final ConsultorioService service;

    private final JTextField tfNomePaciente = new JTextField(20);
    private final JTextField tfCpf = new JTextField(20);
    private final JTextField tfNomeMedico = new JTextField(20);
    private final JTextField tfEspecialidade = new JTextField(20);
    private final JTextField tfDataConsulta = new JTextField(20);
    private final JTextField tfDiagnostico = new JTextField(20);
    private final JTextField tfPrescricao = new JTextField(20);

    public ConsultorioGui(ConsultorioService service) {
        this.service = service;
        setTitle("Prontuário Clínica UniAlfa");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());

        panel.add(new JLabel("Nome do Paciente:"), montarGrid(0, 0));
        panel.add(tfNomePaciente, montarGrid(1, 0));
        panel.add(new JLabel("CPF do Paciente:"), montarGrid(0, 1));
        panel.add(tfCpf, montarGrid(1, 1));

        panel.add(new JLabel("Nome do Médico:"), montarGrid(0, 2));
        panel.add(tfNomeMedico, montarGrid(1, 2));
        panel.add(new JLabel("Especialidade:"), montarGrid(0, 3));
        panel.add(tfEspecialidade, montarGrid(1, 3));

        panel.add(new JLabel("Data da Consulta (dd/MM/yyyy):"), montarGrid(0, 4));
        panel.add(tfDataConsulta, montarGrid(1, 4));
        panel.add(new JLabel("Diagnóstico:"), montarGrid(0, 5));
        panel.add(tfDiagnostico, montarGrid(1, 5));
        panel.add(new JLabel("Prescrição:"), montarGrid(0, 6));
        panel.add(tfPrescricao, montarGrid(1, 6));

        JButton btSalvar = new JButton("Salvar");
        btSalvar.addActionListener(this::salvarConsulta);
        panel.add(btSalvar, montarGrid(0, 7));

        JButton btListar = new JButton("Listar");
        btListar.addActionListener(e -> JOptionPane.showMessageDialog(this, service.listar()));
        panel.add(btListar, montarGrid(1, 7));

        add(panel);
    }

    private void salvarConsulta(ActionEvent e) {
        try {
        if (tfNomePaciente.getText().isEmpty() || tfCpf.getText().isEmpty() || tfNomeMedico.getText().isEmpty()
        || tfEspecialidade.getText().isEmpty() || tfDataConsulta.getText().isEmpty() || tfDiagnostico.getText().isEmpty() ||
        tfPrescricao.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos os campos devem ser preenchidos corretamente.");
            return;
        }

            Paciente paciente = new Paciente(tfNomePaciente.getText(), tfCpf.getText());
            Medico medico = new Medico(tfNomeMedico.getText(), tfEspecialidade.getText());
            LocalDate data = LocalDate.parse(tfDataConsulta.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            Consulta consulta = new Consulta(paciente, medico, data, tfDiagnostico.getText(), tfPrescricao.getText());
            service.salvar(consulta);
            JOptionPane.showMessageDialog(this, "Consulta salva com sucesso!");
            limparCampos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
        }
    }

    private void limparCampos() {
        tfNomePaciente.setText("");
        tfCpf.setText("");
        tfNomeMedico.setText("");
        tfEspecialidade.setText("");
        tfDataConsulta.setText("");
        tfDiagnostico.setText("");
        tfPrescricao.setText("");
    }
}
