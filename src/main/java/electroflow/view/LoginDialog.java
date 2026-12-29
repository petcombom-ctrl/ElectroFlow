package electroflow.view;
import electroflow.dao.UsuarioDAO;
import javax.swing.*;
import java.awt.*;
public class LoginDialog extends JDialog {
    private final JTextField email=new JTextField("admin@electroflow.local",22);
    private final JPasswordField senha=new JPasswordField(22);
    public LoginDialog(){setTitle("ElectroFlow | Acesso ao sistema");setModal(true);setDefaultCloseOperation(DISPOSE_ON_CLOSE);setSize(420,250);setLocationRelativeTo(null);JPanel p=new JPanel(new GridBagLayout());p.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));GridBagConstraints g=new GridBagConstraints();g.insets=new Insets(7,7,7,7);g.fill=GridBagConstraints.HORIZONTAL;g.gridx=0;g.gridy=0;g.gridwidth=2;JLabel title=new JLabel("ELECTROFLOW",SwingConstants.CENTER);title.setFont(title.getFont().deriveFont(Font.BOLD,23f));p.add(title,g);g.gridwidth=1;g.gridy++;p.add(new JLabel("E-mail:"),g);g.gridx=1;p.add(email,g);g.gridx=0;g.gridy++;p.add(new JLabel("Senha:"),g);g.gridx=1;p.add(senha,g);g.gridx=0;g.gridy++;g.gridwidth=2;JButton entrar=new JButton("Entrar");entrar.addActionListener(e->autenticar());p.add(entrar,g);getRootPane().setDefaultButton(entrar);add(p);}
    private void autenticar(){try{var usuario=new UsuarioDAO().autenticar(email.getText(),new String(senha.getPassword()));if(usuario==null){JOptionPane.showMessageDialog(this,"E-mail ou senha inválidos, ou conta inativa.","Acesso negado",JOptionPane.WARNING_MESSAGE);return;}dispose();new AppFrame(usuario.id(),usuario.nome(),usuario.cargo()).setVisible(true);}catch(Exception ex){JOptionPane.showMessageDialog(this,"Falha ao acessar o banco de dados:\n"+ex.getMessage()+"\n\nConfira o MySQL e as configurações de conexão.","Erro de conexão",JOptionPane.ERROR_MESSAGE);}}
}
