import java.awt.Button;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
class calculator extends Frame implements ActionListener {

    private static final long serialVersionUID = 1L;

    Label l1, l2;
    TextField t1, t2, t3;

    Button b1, b2, b3, b4;

  public calculator(){


  super("Calculator");


  
 addWindowListener(new WindowAdapter() {
 public void windowClosing(WindowEvent e) {
 dispose(); // closes the frame
 System.exit(0); // terminates program
 }});

 FlowLayout fl=new FlowLayout();
      setLayout(fl);     
       t1=new TextField(5);
      add(t1);
       t2=new TextField(5);
      add(t2);
      b1=new Button("+");
      add(b1);
      b2=new Button("-");
      add(b2);
      b3=new Button("*");
      add(b3);
      b4=new Button("/");
      add(b4);    
      l1=new Label("Result here:");
      add(l1);
       t3=new TextField(" ");
      add(t3);
      l2=new Label("");
      add(l2);
      b1.addActionListener(this);
      b2.addActionListener(this);
      b3.addActionListener(this);
      b4.addActionListener(this);
      setSize(300,200);
      setVisible(true);}
      public void actionPerformed(ActionEvent e){
        int a=Integer.parseInt(t1.getText());
        int b=Integer.parseInt(t2.getText());
        int result=0;
      if(e.getSource() == b1)
        result=a + b;
    else if(e.getSource()==b2)
        result=a-b;
    else if(e.getSource()==b3)
        result=a*b;
    else
        result=a/b;
    t3.setText(String.valueOf(result));
}
public static void main(String[] args){
    new calculator();
}
}