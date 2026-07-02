import javax.swing.*;
public class ducks
{    
    private static ImageIcon baseDuck = new ImageIcon(ducks.class.getResource("BaseDuck.gif"));
    public static void main(String[] args)
    {
        JOptionPane.showMessageDialog(null,"","intro",0, baseDuck);
    }
}
