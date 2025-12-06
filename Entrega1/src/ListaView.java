import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public class ListaView extends JDialog {

    public ListaView(JFrame main, String[][] livros)
    {
        super(main, "Adicinar Livro", true);
        setSize(350, 150);
        setLocationRelativeTo(main); // centraliza em relação ao frame principal        
        addComponents(livros);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE); 
    }

    private void addComponents( String[][] livros)
    {
        JPanel mainPanel = new JPanel();

        mainPanel.setSize(350, 250);
        mainPanel.setLayout(null);

        String[] colunas = {"Titulo", "Autor"};

        DefaultTableModel modelo = new DefaultTableModel(colunas,0);

        for (int i = 0; i<100;i++)
        {
            if (livros[i][0] != null )
            {
                Object[] linha = {livros[i][1], livros[i][0]};
                modelo.addRow(linha);
                
            }
        }

        JTable tabela = new JTable(modelo);
        
        JScrollPane scroll = new JScrollPane(tabela);

        this.add(scroll);

    }
}
