package view;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;
import model.Paciente;

public class PacienteTableModel extends AbstractTableModel {
    public static final int COL_CODIGO = 0;
    public static final int COL_NOME = 1;
    public static final int COL_CPF = 2;
    public static final int COL_CONVENIO = 3;
    
    private ArrayList<Paciente> lista;
    
    public PacienteTableModel(ArrayList<Paciente> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return 4; // Quantidade de colunas
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Paciente paciente = lista.get(rowIndex);
        switch(columnIndex) {
            case COL_CODIGO: return paciente.getCodigo();
            case COL_NOME: return paciente.getNome();
            case COL_CPF: return paciente.getCpf();
            case COL_CONVENIO: return paciente.getConvenio();
        }
        return "";
    }
    
    @Override
    public String getColumnName(int column) {
        switch(column) {
            case COL_CODIGO: return "Código";
            case COL_NOME: return "Nome";
            case COL_CPF: return "CPF";
            case COL_CONVENIO: return "Convênio";
        }
        return "";
    }
}