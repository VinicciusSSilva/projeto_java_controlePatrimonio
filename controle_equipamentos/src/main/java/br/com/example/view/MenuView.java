package br.com.example.view;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import java.awt.GridLayout;
import java.util.ArrayList;

import br.com.example.controller.EquipamentoController;
import br.com.example.model.Computador;
import br.com.example.model.Equipamento;
import br.com.example.model.Projetor;

public class MenuView {

    private final EquipamentoController controller = new EquipamentoController();

    public void iniciar() {
        String[] opcoes = { "Cadastrar Computador", "Cadastrar Projetor", "Listar Todos", "Filtrar por Laboratório",
                "Buscar por Patrimônio", "Atualizar Equipamento", "Excluir Equipamento", "Sair" };

        while (true) {
            int escolha = JOptionPane.showOptionDialog(null,
                    "Escolha uma operação:", "Controle de Laboratório",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                    null, opcoes, opcoes[0]);

            try {
                switch (escolha) {
                    case 0:
                        cadastrar(true);
                        break;
                    case 1:
                        cadastrar(false);
                        break;
                    case 2:
                        listarEquipamentos();
                        break;
                    case 3:
                        filtrarPorLaboratorio();
                        break;
                    case 4:
                        buscarEquipamento();
                        break;
                    case 5:
                        atualizarEquipamento();
                        break;
                    case 6:
                        excluirEquipamento();
                        break;
                    case 7:
                    case JOptionPane.CLOSED_OPTION:
                        int confirmacao = JOptionPane.showConfirmDialog(null,
                                "Deseja realmente encerrar o sistema?", "Sair",
                                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

                        if (confirmacao == JOptionPane.YES_OPTION) {
                            JOptionPane.showMessageDialog(null, "Encerrando o sistema.");
                            System.exit(0);
                        }
                        break;
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro inesperado: " + e.getMessage(), "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cadastrar(boolean isComputador) {
        JTextField patrimonioField = new JTextField();
        JTextField descricaoField = new JTextField();
        JTextField laboratorioField = new JTextField();

        String[] opcoesSituacao = { "Disponível", "Em uso", "Em manutenção" };
        JComboBox<String> situacaoBox = new JComboBox<>(opcoesSituacao);

        JTextField extraField = new JTextField();

        JPanel painelFormulario = new JPanel(new GridLayout(0, 1));

        painelFormulario.add(new JLabel("Patrimônio (Apenas números, > 0):"));
        painelFormulario.add(patrimonioField);

        painelFormulario.add(new JLabel("Descrição (Obrigatório):"));
        painelFormulario.add(descricaoField);

        painelFormulario.add(new JLabel("Laboratório (Obrigatório):"));
        painelFormulario.add(laboratorioField);

        painelFormulario.add(new JLabel("Situação:"));
        painelFormulario.add(situacaoBox);

        if (isComputador) {
            painelFormulario.add(new JLabel("Memória RAM em GB (Apenas números, > 0):"));
        } else {
            painelFormulario.add(new JLabel("Luminosidade em Lumens (Apenas números, > 0):"));
        }
        painelFormulario.add(extraField);

        int resultado = JOptionPane.showConfirmDialog(null, painelFormulario,
                isComputador ? "Novo Cadastro: Computador" : "Novo Cadastro: Projetor",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (resultado == JOptionPane.OK_OPTION) {
            try {
                int patrimonio = Integer.parseInt(patrimonioField.getText().trim());
                String descricao = descricaoField.getText().trim();
                String laboratorio = laboratorioField.getText().trim();
                String situacao = (String) situacaoBox.getSelectedItem();
                int valorExtra = Integer.parseInt(extraField.getText().trim());

                if (patrimonio <= 0 || valorExtra <= 0) {
                    JOptionPane.showMessageDialog(null, "Patrimônio e campo numérico devem ser maiores que zero!",
                            "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (descricao.isEmpty() || laboratorio.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Descrição e Laboratório não podem estar vazios!", "Erro",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Equipamento eq;
                if (isComputador) {
                    eq = new Computador(patrimonio, descricao, laboratorio, situacao, valorExtra);
                } else {
                    eq = new Projetor(patrimonio, descricao, laboratorio, situacao, valorExtra);
                }

                if (controller.cadastrarEquipamento(eq)) {
                    JOptionPane.showMessageDialog(null, "Cadastrado com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao cadastrar. Verifique o banco de dados.", "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Valores numéricos inválidos.", "Erro de Entrada",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void listarEquipamentos() {
        ArrayList<Equipamento> lista = controller.listarEquipamentos();
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum equipamento encontrado.");
            return;
        }

        StringBuilder sb = new StringBuilder("Equipamentos:\n\n");
        for (Equipamento eq : lista) {
            sb.append("Patrimônio: ").append(eq.getPatrimonio())
                    .append(" | ").append(eq.getDescricao())
                    .append(" (").append(eq.getSituacao()).append(")\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Lista", JOptionPane.INFORMATION_MESSAGE);
    }

    private void buscarEquipamento() {
        try {
            int patrimonio = Integer.parseInt(JOptionPane.showInputDialog("Informe o Patrimônio:"));
            Equipamento eq = controller.buscarEquipamento(patrimonio);

            if (eq != null) {
                String detalhes = "Tipo: " + (eq instanceof Computador ? "Computador" : "Projetor") + "\n"
                        + "Patrimônio: " + eq.getPatrimonio() + "\n"
                        + "Descrição: " + eq.getDescricao() + "\n"
                        + "Laboratório: " + eq.getLaboratorio() + "\n"
                        + "Situação: " + eq.getSituacao() + "\n";

                if (eq instanceof Computador)
                    detalhes += "RAM: " + ((Computador) eq).getMemoriaRAM() + "GB";
                else
                    detalhes += "Luminosidade: " + ((Projetor) eq).getLuminosidade() + " Lumens";

                JOptionPane.showMessageDialog(null, detalhes, "Detalhes", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Equipamento não encontrado.", "Aviso",
                        JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Patrimônio inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void filtrarPorLaboratorio() {
        String lab = JOptionPane.showInputDialog("Informe o nome do laboratório:");
        if (lab == null || lab.trim().isEmpty())
            return;

        ArrayList<Equipamento> lista = controller.listarPorLaboratorio(lab);
        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum equipamento encontrado no laboratório: " + lab);
            return;
        }

        StringBuilder sb = new StringBuilder("Equipamentos no laboratório " + lab + ":\n\n");
        for (Equipamento eq : lista) {
            sb.append("Patrimônio: ").append(eq.getPatrimonio())
                    .append(" | ").append(eq.getDescricao())
                    .append(" (").append(eq.getSituacao()).append(")\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Filtro por Laboratório", JOptionPane.INFORMATION_MESSAGE);
    }

    private void atualizarEquipamento() {
        try {
            int patrimonio = Integer.parseInt(JOptionPane.showInputDialog("Patrimônio do equipamento a atualizar:"));
            Equipamento eq = controller.buscarEquipamento(patrimonio);

            if (eq == null) {
                JOptionPane.showMessageDialog(null, "Equipamento não encontrado.");
                return;
            }

            JTextField descricaoField = new JTextField(eq.getDescricao());
            JTextField laboratorioField = new JTextField(eq.getLaboratorio());

            String[] opcoesSituacao = { "Disponível", "Em uso", "Em manutenção" };
            JComboBox<String> situacaoBox = new JComboBox<>(opcoesSituacao);
            situacaoBox.setSelectedItem(eq.getSituacao());

            JTextField extraField = new JTextField();

            JPanel painelFormulario = new JPanel(new GridLayout(0, 1));

            painelFormulario.add(new JLabel("Nova Descrição:"));
            painelFormulario.add(descricaoField);

            painelFormulario.add(new JLabel("Novo Laboratório:"));
            painelFormulario.add(laboratorioField);

            painelFormulario.add(new JLabel("Nova Situação:"));
            painelFormulario.add(situacaoBox);

            if (eq instanceof Computador) {
                extraField.setText(String.valueOf(((Computador) eq).getMemoriaRAM()));
                painelFormulario.add(new JLabel("Nova RAM (GB):"));
            } else if (eq instanceof Projetor) {
                extraField.setText(String.valueOf(((Projetor) eq).getLuminosidade()));
                painelFormulario.add(new JLabel("Nova Luminosidade:"));
            }
            painelFormulario.add(extraField);

            int resultado = JOptionPane.showConfirmDialog(null, painelFormulario, "Atualizar Equipamento",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (resultado == JOptionPane.OK_OPTION) {
                eq.setDescricao(descricaoField.getText().trim());
                eq.setLaboratorio(laboratorioField.getText().trim());
                eq.setSituacao((String) situacaoBox.getSelectedItem());

                int valorExtra = Integer.parseInt(extraField.getText().trim());

                if (valorExtra <= 0) {
                    JOptionPane.showMessageDialog(null, "O valor deve ser maior que zero!", "Erro",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (eq.getDescricao().isEmpty() || eq.getLaboratorio().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Descrição e Laboratório não podem estar vazios!", "Erro",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (eq instanceof Computador) {
                    ((Computador) eq).setMemoriaRAM(valorExtra);
                } else if (eq instanceof Projetor) {
                    ((Projetor) eq).setLuminosidade(valorExtra);
                }

                if (controller.atualizarEquipamento(eq)) {
                    JOptionPane.showMessageDialog(null, "Atualizado com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao atualizar.");
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Valores numéricos inválidos.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluirEquipamento() {
        try {
            int patrimonio = Integer.parseInt(JOptionPane.showInputDialog("Patrimônio para excluir:"));
            Equipamento eq = controller.buscarEquipamento(patrimonio);

            if (eq == null) {
                JOptionPane.showMessageDialog(null, "Equipamento não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int confirmacao = JOptionPane.showConfirmDialog(null,
                    "Tem certeza que deseja excluir o patrimônio " + patrimonio + "?\n" + eq.getDescricao(),
                    "Confirmar Exclusão", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (confirmacao == JOptionPane.YES_OPTION) {
                if (controller.excluirEquipamento(patrimonio)) {
                    JOptionPane.showMessageDialog(null, "Excluído com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(null, "Falha na exclusão.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Patrimônio inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}