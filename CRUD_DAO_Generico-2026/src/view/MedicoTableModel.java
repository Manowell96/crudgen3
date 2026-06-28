package view;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import model.Medico;

public class MedicoTableModel extends AbstractTableModel {
    
    // Constantes para identificar cada coluna
    public static final int COL_CODIGO = 0;
    public static final int COL_NOME = 1;
    public static final int COL_CRM = 2;
    public static final int COL_ESPECIALIDADE = 3;
    
    private ArrayList<Medico> lista;
    
    // Construtor que recebe a lista vinda do banco de dados
    public MedicoTableModel(ArrayList<Medico> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() {
        return lista.size(); // Quantidade de linhas = tamanho da lista
    }

    @Override
    public int getColumnCount() {
        return 4; // Quantidade de colunas (Código, Nome, CRM, Especialidade)
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        // Pega o médico da linha específica
        Medico medico = lista.get(rowIndex);
        
        // Retorna o dado correto de acordo com a coluna
        switch(columnIndex) {
            case COL_CODIGO: return medico.getCodigo();
            case COL_NOME: return medico.getNome();
            case COL_CRM: return medico.getCrm();
            case COL_ESPECIALIDADE: return medico.getEspecialidade();
        }
        return "";
    }
    
    @Override
    public String getColumnName(int column) {
        // Define o título de cada coluna que vai aparecer no topo da tabela
        switch(column) {
            case COL_CODIGO: return "Código";
            case COL_NOME: return "Nome";
            case COL_CRM: return "CRM";
            case COL_ESPECIALIDADE: return "Especialidade";
        }
        return "";
    }
}