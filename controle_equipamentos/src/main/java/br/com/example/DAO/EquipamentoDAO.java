package br.com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import br.com.example.conexao.Conexao;
import br.com.example.model.Equipamento; 
import br.com.example.model.Computador; 
import br.com.example.model.Projetor; 

public class EquipamentoDAO {
    public boolean cadastrar(Equipamento equipamento) {
        String sql = "INSERT INTO equipamento (patrimonio, descricao, laboratorio, situacao) VALUES (?, ?, ?, ?)";
        Connection conexao = null;
        try {
            conexao = Conexao.conectar();
            conexao.setAutoCommit(false); 
            try (PreparedStatement comando = conexao.prepareStatement(sql)) { 
                comando.setInt(1, equipamento.getPatrimonio());
                comando.setString(2, equipamento.getDescricao());
                comando.setString(3, equipamento.getLaboratorio());
                comando.setString(4, equipamento.getSituacao());
                comando.executeUpdate();
            }
            if (equipamento instanceof Computador) {
                Computador comp = (Computador) equipamento;
                String sqlComp = "INSERT INTO computador (equipamento_patrimonio, memoriaRam) VALUES (?, ?)";
                try (PreparedStatement stmtComp = conexao.prepareStatement(sqlComp)) {
                    stmtComp.setInt(1, comp.getPatrimonio());
                    stmtComp.setInt(2, comp.getMemoriaRAM());
                    stmtComp.executeUpdate();
                }
            } else if (equipamento instanceof Projetor) {
                Projetor proj = (Projetor) equipamento;
                String sqlProj = "INSERT INTO projetor (equipamento_patrimonio, luminosidade) VALUES (?, ?)";
                try (PreparedStatement stmtProj = conexao.prepareStatement(sqlProj)) {
                    stmtProj.setInt(1, proj.getPatrimonio());
                    stmtProj.setInt(2, proj.getLuminosidade());
                    stmtProj.executeUpdate();
                }
            }
            conexao.commit(); 
            return true;

        } catch (SQLException e) {
            if (conexao != null) { 
                try {
                    conexao.rollback(); 
                } catch (SQLException ex) {
                    System.err.println("Erro ao realizar rollback: " + ex.getMessage());
                }
            }
            System.err.println("Erro ao cadastrar equipamento: " + e.getMessage());
            return false;

        } finally {
            if (conexao != null) {
                try {
                    conexao.setAutoCommit(true); 
                    conexao.close(); 
                } catch (SQLException e) {
                    System.err.println("Erro ao fechar a conexão: " + e.getMessage());
                }
            }
        }
    }

    public ArrayList<Equipamento> listar() {
        ArrayList<Equipamento> lista = new ArrayList<>(); 
        String sql = "SELECT e.patrimonio, e.descricao, e.laboratorio, e.situacao, " +
                "c.memoriaRam, p.luminosidade " +
                "FROM equipamento e " +
                "LEFT JOIN computador c ON e.patrimonio = c.equipamento_patrimonio " +
                "LEFT JOIN projetor p ON e.patrimonio = p.equipamento_patrimonio";

        try (Connection conexao = Conexao.conectar(); 
                PreparedStatement comando = conexao.prepareStatement(sql); 
                ResultSet resultado = comando.executeQuery()) { 
            while (resultado.next()) { 
                int patrimonio = resultado.getInt("patrimonio");
                String descricao = resultado.getString("descricao");
                String laboratorio = resultado.getString("laboratorio");
                String situacao = resultado.getString("situacao");

                if (resultado.getObject("memoriaRam") != null) { 
                    int ram = resultado.getInt("memoriaRam");
                    Computador c = new Computador(patrimonio, descricao, laboratorio, situacao, ram);
                    lista.add(c); 
                } else if (resultado.getObject("luminosidade") != null) {
                    int lum = resultado.getInt("luminosidade");
                    Projetor p = new Projetor(patrimonio, descricao, laboratorio, situacao, lum);
                    lista.add(p); 
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar equipamentos: " + e.getMessage());
        }

        return lista; 
    }

    public boolean excluir(int patrimonio) {
        String sql = "DELETE FROM equipamento WHERE patrimonio = ?"; 
        try (Connection conexao = Conexao.conectar(); 
                PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setInt(1, patrimonio);
            return comando.executeUpdate() > 0; 
        } catch (SQLException e) { 
            System.out.println("Erro ao excluir o equipamento: " + e.getMessage());
            return false;
        }
    }

    public Equipamento buscar(int patrimonio) {
        String sql = "SELECT e.descricao, e.laboratorio, e.situacao, c.memoriaRam, p.luminosidade " +
                "FROM equipamento e " +
                "LEFT JOIN computador c ON e.patrimonio = c.equipamento_patrimonio " +
                "LEFT JOIN projetor p ON e.patrimonio = p.equipamento_patrimonio " +
                "WHERE e.patrimonio = ?"; 

        try (Connection conexao = Conexao.conectar();
                PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, patrimonio);
            try (ResultSet resultado = comando.executeQuery()) { 
                if (resultado.next()) { 
                    String descricao = resultado.getString("descricao");
                    String laboratorio = resultado.getString("laboratorio");
                    String situacao = resultado.getString("situacao");

                    if (resultado.getObject("memoriaRam") != null) { 
                        return new Computador(patrimonio, descricao, laboratorio, situacao,
                                resultado.getInt("memoriaRam")); 
                    } else if (resultado.getObject("luminosidade") != null) { 
                        return new Projetor(patrimonio, descricao, laboratorio, situacao,
                                resultado.getInt("luminosidade")); 
                    }
                }
            }
        } catch (SQLException e) { 
            System.err.println("Erro ao buscar equipamento: " + e.getMessage());
        }
        return null; 
    }

    public ArrayList<Equipamento> listarPorLaboratorio(String laboratorio) {
        ArrayList<Equipamento> lista = new ArrayList<>();
        String sql = "SELECT e.patrimonio, e.descricao, e.laboratorio, e.situacao, c.memoriaRam, p.luminosidade " +
                "FROM equipamento e " +
                "LEFT JOIN computador c ON e.patrimonio = c.equipamento_patrimonio " +
                "LEFT JOIN projetor p ON e.patrimonio = p.equipamento_patrimonio " +
                "WHERE e.laboratorio LIKE ?"; 

        try (Connection conexao = Conexao.conectar();
                PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, "%" + laboratorio + "%"); 
            try (ResultSet resultado = comando.executeQuery()) {
                while (resultado.next()) {
                    int patrimonio = resultado.getInt("patrimonio");
                    String descricao = resultado.getString("descricao");
                    String lab = resultado.getString("laboratorio");
                    String situacao = resultado.getString("situacao");

                    if (resultado.getObject("memoriaRam") != null) {
                        lista.add(new Computador(patrimonio, descricao, lab, situacao, resultado.getInt("memoriaRam")));
                    } else if (resultado.getObject("luminosidade") != null) {
                        lista.add(new Projetor(patrimonio, descricao, lab, situacao, resultado.getInt("luminosidade")));
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar por laboratório: " + e.getMessage());
        }
        return lista;
    }

    public boolean atualizar(Equipamento equipamento) {
        String sqlEquip = "UPDATE equipamento SET descricao = ?, laboratorio = ?, situacao = ? WHERE patrimonio = ?";
        Connection conexao = null; 

        try {
            conexao = Conexao.conectar(); 
            conexao.setAutoCommit(false); 

            try (PreparedStatement comando = conexao.prepareStatement(sqlEquip)) { 
                comando.setString(1, equipamento.getDescricao());
                comando.setString(2, equipamento.getLaboratorio());
                comando.setString(3, equipamento.getSituacao());
                comando.setInt(4, equipamento.getPatrimonio());
                comando.executeUpdate();
            }

            if (equipamento instanceof Computador) { 
                String sqlComp = "UPDATE computador SET memoriaRam = ? WHERE equipamento_patrimonio = ?";
                try (PreparedStatement stmtComp = conexao.prepareStatement(sqlComp)) {
                    stmtComp.setInt(1, ((Computador) equipamento).getMemoriaRAM());
                    stmtComp.setInt(2, equipamento.getPatrimonio());
                    stmtComp.executeUpdate();
                }
            } else if (equipamento instanceof Projetor) {
                String sqlProj = "UPDATE projetor SET luminosidade = ? WHERE equipamento_patrimonio = ?";
                try (PreparedStatement stmtProj = conexao.prepareStatement(sqlProj)) {
                    stmtProj.setInt(1, ((Projetor) equipamento).getLuminosidade());
                    stmtProj.setInt(2, equipamento.getPatrimonio());
                    stmtProj.executeUpdate();
                }
            }

            conexao.commit(); 
            return true;

        } catch (SQLException e) { 
            if (conexao != null) { 
                try {
                    conexao.rollback(); 
                } catch (SQLException ex) {
                    System.err.println("Erro ao realizar rollback: " + ex.getMessage());
                }
            }
            return false;
        } finally { 
            if (conexao != null) {
                try {
                    conexao.setAutoCommit(true); 
                    conexao.close(); 
                } catch (SQLException e) {
                    System.err.println("Erro ao fechar conexão: " + e.getMessage());
                }
            }
        }
    }
}