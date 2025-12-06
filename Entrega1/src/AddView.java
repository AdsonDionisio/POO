import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JTextField;


public class AddView extends JDialog{

    private String [] livro = new String[2] ;
    
    public AddView(JFrame main){

        super(main, "Adicinar Livro", true);
        setSize(350, 150);
        setLocationRelativeTo(main); // centraliza em relação ao frame principal        
        addComponents();
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE); 

    }

    private void addComponents()
    {
        JPanel mainPanel = new JPanel();

        mainPanel.setSize(350, 250);
        mainPanel.setLayout(null);

        JLabel lblTitulo = new JLabel();
        lblTitulo.setText("Título do Livro:");
        lblTitulo.setBounds(10,10,220,30);
        mainPanel.add(lblTitulo);

        JTextField txtTitulo = new JTextField(50);
        txtTitulo.setBounds(100,15,220,25);
        mainPanel.add(txtTitulo);


        JLabel lblAutor = new JLabel();
        lblAutor.setText("Nome Autor:");
        lblAutor.setBounds(10,30,220,50);
        mainPanel.add(lblAutor);

        JTextField txtAutor = new JTextField(50);
        txtAutor.setBounds(100,45,220,25);
        mainPanel.add(txtAutor);
        
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(220,80,100,25);
        btnSalvar.addActionListener( e-> {
          
        
            if (this.validadados(txtAutor, txtTitulo))
            {
                livro [0] = txtAutor.getText();
                livro [1] = txtTitulo.getText(); 
                dispose();
            }
            

        });


        mainPanel.add(btnSalvar);


        add(mainPanel);

        
    }

    private boolean validadados(JTextField txtAutor, JTextField txtTitulo)
    {
        
        if (txtAutor.getText().length() == 0)
        {
            JOptionPane.showMessageDialog(
                    this,        // janela pai (ex: this ou null)
                    "Preencha o nome do autor" ,  // mensagem
                    "Erro",              // título
                    JOptionPane.ERROR_MESSAGE   // tipo de ícone
                );
                return false;
        }
        if (txtTitulo.getText().length() == 0) 
        {
            JOptionPane.showMessageDialog(
                    this,        // janela pai (ex: this ou null)
                    "Preencha o título do livro" ,  // mensagem
                    "Erro",              // título
                    JOptionPane.ERROR_MESSAGE   // tipo de ícone
                );
                return false;
        }
        return true;
    }

    public String[] getLivro(){
                
        return this.livro;
        
    }
    
}
