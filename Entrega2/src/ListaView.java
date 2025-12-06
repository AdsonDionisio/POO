import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;


public class ListaView extends JDialog {

    public ListaView(JFrame main, Biblioteca biblioteca )
    {
        super(main, "Adicinar Livro", true);
        setSize(350, 150);
        setLocationRelativeTo(main); // centraliza em relação ao frame principal        
        addComponents(biblioteca.getMateriais());
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE); 
    }

    private void addComponents( ArrayList<Material> materiais)
    {
        JPanel mainPanel = new JPanel();

        mainPanel.setSize(350, 250);
        mainPanel.setLayout(null);

        String[] colunas = {"Titulo", "Autor"};

        DefaultTableModel modelo = new DefaultTableModel(colunas,0);

        for( Material material: materiais){
            
            Object[] linha = { material.getTitulo(), material.getAutor()};
            modelo.addRow(linha);

        }

        JTable tabela = new JTable(modelo);
        
        JScrollPane scroll = new JScrollPane(tabela);

        this.add(scroll);

    }
}
