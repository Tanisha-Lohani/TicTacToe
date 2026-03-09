import java.awt.*;
import java.awt.event.*;
class TicTacToe extends Frame implements ActionListener
{
    static Button b1,b2,b3,b4,b5,b6,b7,b8,b9;
    static Label lbl1;
    String letter;
    int c=0;
    Boolean win=false;
    public static void main (String arr[]){
        TicTacToe t=new TicTacToe();
        Label lbl=new Label("Welcome to TicTacToe Game");
        Panel p=new Panel();
        p.setLayout(new GridLayout(3,3));
        b1=new Button("");
        b2=new Button("");
        b3=new Button("");
        b4=new Button("");
        b5=new Button("");
        b6=new Button("");
        b7=new Button("");
        b8=new Button("");
        b9=new Button("");
        p.add(b1);
        p.add(b2);
        p.add(b3);
        p.add(b4);
        p.add(b5);
        p.add(b6);
        p.add(b7);
        p.add(b8);
        p.add(b9);
        t.setLayout(new BorderLayout());
        t.add(lbl,BorderLayout.NORTH);
        t.add(p,BorderLayout.CENTER);
        lbl1=new Label();
        Label lbl2=new Label("Developed by Tanisha");
        Panel p1=new Panel();
        p1.setLayout(new FlowLayout());
        p1.add(lbl1);
        p1.add(lbl2);
        t.add(p1,BorderLayout.SOUTH);
        t.setTitle("TicTacToe");
        t.setVisible(true);
        t.setSize(400,375);
        b1.addActionListener(t);
        b2.addActionListener(t);
        b3.addActionListener(t);
        b4.addActionListener(t);
        b5.addActionListener(t);
        b6.addActionListener(t);
        b7.addActionListener(t);
        b8.addActionListener(t);
        b9.addActionListener(t);
    }
   
    public void actionPerformed(ActionEvent e){
        c++;
        if(c % 2 == 0)
            letter="O";
        else
            letter="X";
        if(e.getSource()==b1)
        {
          b1.setLabel(letter);
          b1.setEnabled(false);
        }
        else if(e.getSource()==b2)
        {
            b2.setLabel(letter);
            b2.setEnabled(false);
        }
        else if(e.getSource()==b3)
        {
            b3.setLabel(letter);
            b3.setEnabled(false);
        }
         
        else if(e.getSource()==b4)
        {
            b4.setLabel(letter);
            b4.setEnabled(false);
        }
        else if(e.getSource()==b5)
        {
            b5.setLabel(letter);
            b5.setEnabled(false);
        }
        else if(e.getSource() ==b6)
        {
            b6.setLabel(letter);
            b6.setEnabled(false);
        }
        else if(e.getSource()==b7)
        {
            b7.setLabel(letter);
            b7.setEnabled(false);
        }
        else if(e.getSource()==b8)
        {
            b8.setLabel(letter);
            b8.setEnabled(false);
        }
        else if(e.getSource()==b9)
        {
            b9.setLabel(letter);
            b9.setEnabled(false);
        }
        if(b1.getLabel()==b2.getLabel()&& b2.getLabel()==b3.getLabel()&&b3.getLabel()!="")
        {
            win=true;
            letter=b1.getLabel();

        }
        else if(b4.getLabel()==b5.getLabel()&&b5.getLabel()==b6.getLabel()&&b6.getLabel()!="")
        {
            win=true;
            letter=b4.getLabel();
        }
        else if(b7.getLabel()==b8.getLabel()&&b8.getLabel()==b9.getLabel()&&b9.getLabel()!="")
        {
            win=true;
            letter=b7.getLabel();
        }
        else if(b1.getLabel()==b4.getLabel()&&b4.getLabel()==b7.getLabel()&&b7.getLabel()!="")
        {
            win=true;
            letter=b1.getLabel();
        }
        else if(b2.getLabel()==b5.getLabel()&&b5.getLabel()==b8.getLabel()&&b8.getLabel()!="")
        {
            win=true;
            letter=b2.getLabel();
        }
        else if(b3.getLabel()==b6.getLabel()&&b6.getLabel()==b9.getLabel()&&b9.getLabel()!="")
        {
            win=true;
            letter=b3.getLabel();
        }
        else if(b1.getLabel()==b5.getLabel()&&b5.getLabel()==b9.getLabel()&&b9.getLabel()!="")
        {
            win=true;
            letter=b1.getLabel();
        }
        else if(b3.getLabel()==b5.getLabel()&&b5.getLabel()==b7.getLabel()&&b7.getLabel()!="")
        {
            win=true;
            letter=b3.getLabel();
        }
        if(c==9&&win == false)
            lbl1.setText("Draw");
    
            
        else if(win==true){
            lbl1.setText(letter+"win");
                }
    }
}