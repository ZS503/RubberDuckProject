import javax.swing.*;
public class ducks
{    
    private static ImageIcon baseDuck = new ImageIcon(ducks.class.getResource("BaseDuck.gif"));
    private static ImageIcon mathDuck = new ImageIcon(ducks.class.getResource("MathDuck.gif"));
    private static ImageIcon englishDuck = new ImageIcon(ducks.class.getResource("EnglishDuck.gif"));
    private static ImageIcon csDuck = new ImageIcon(ducks.class.getResource("CSDuck.gif"));
    public static void main(String[] args)
    {
        JOptionPane.showMessageDialog(null,"","Welcome to the rubber duck project!\nThe purpose of this project is to help devlopers solve difficult problems by just being a listening ear  ",0, baseDuck);
        String[] problemOptions = {"Math", "English", "Computer Sci"};
        int problemType = JOptionPane.showOptionDialog(null, "What is your Probelm", null, 0, 0, baseDuck, problemOptions, null);
        if(problemType == 0)
        {

        }
        else if(problemType == 1)
        {

        }
        else // 2
        {
            csMethod();                
        }
    }

    public static void mathMethod()
    {

    }

    public static void englishMethod()
    {
        
    }

    public static void csMethod()
    {
        String problem = (String)JOptionPane.showInputDialog(null,"Whats the issue?","",0,csDuck,null,"");
        String[] problemSplit = problem.split(" ");
        if(problemSplit.length > 100)
        {
            
        }
        else if(problemSplit.length > 50)
        {

        }
        else
        {
            
        }
    }
}
