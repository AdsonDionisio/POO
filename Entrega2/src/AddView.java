import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import org.xml.sax.SAXException;


public class AddView extends JDialog{

    private Material material;
    
    public AddView(JFrame main){

        super(main, "Adicinar Livro", true);
        setSize(350, 220);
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
        lblTitulo.setBounds(10,40,220,30);
        mainPanel.add(lblTitulo);

        JTextField txtTitulo = new JTextField(50);
        txtTitulo.setBounds(100,45,220,25);
        mainPanel.add(txtTitulo);


        JLabel lblAutor = new JLabel();
        lblAutor.setText("Nome Autor:");
        lblAutor.setBounds(10,60,220,50);
        mainPanel.add(lblAutor);

        JTextField txtAutor = new JTextField(50);
        txtAutor.setBounds(100,75,220,25);
        mainPanel.add(txtAutor);

        // Livro
        JLabel lblGenero = new JLabel();
        lblGenero.setText("Gênero:");
        lblGenero.setBounds(10,90,220,50);
        mainPanel.add(lblGenero);

        JComboBox <Genero> cmbGenero = new JComboBox<>(Genero.values());
        cmbGenero.setBounds(100,105,220,25);
        mainPanel.add(cmbGenero);

        
        // Revista
        JLabel lblNumero = new JLabel();
        lblNumero.setText("Número:");
        lblNumero.setBounds(10,90,220,50);
        lblNumero.setVisible(false);
        mainPanel.add(lblNumero);

        JSpinner spNumero = new JSpinner( new SpinnerNumberModel(1,0,100,1));
        spNumero.setBounds(100,105,220,25);
        spNumero.setVisible(false);
        mainPanel.add(spNumero);


        String [] itens = { "Livro", "Revista"};

        JComboBox<String> combo = new JComboBox<>(itens);
        combo.setBounds(10,10,220,30);
        combo.addActionListener( e-> {
            if(combo.getSelectedItem().equals("Livro")){
                lblNumero.setVisible(false);
                spNumero.setVisible(false);
                lblGenero.setVisible(true);
                cmbGenero.setVisible(true);
            }else {
                lblNumero.setVisible(true);
                spNumero.setVisible(true);
                lblGenero.setVisible(false);
                cmbGenero.setVisible(false);
            }
        });
        mainPanel.add(combo);



        
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(220,140,100,25);
        btnSalvar.addActionListener( e-> {
          
             if(combo.getSelectedItem().equals("Livro")){
                
                material = new Livro(txtAutor.getText(), txtAutor.getText(),Genero.valueOf(cmbGenero.getSelectedItem().toString()));

             }else{

                material = new Revista(txtAutor.getText(), txtAutor.getText(),(int)spNumero.getValue());

             }

            dispose();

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

    public Material getMaterial(){
                
        return this.material;
        
    }
    
}
