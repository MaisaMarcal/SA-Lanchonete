package main.java.com.tecdes.lanchonete.view;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class FormTeste extends  JFrame{

public FormTeste(){
    setSize(420,520);
    setTitle("Teste de Lanchonete - v1.0");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(null);
    setResizable(false);

    JLabel Inicio = new JLabel("Teste");
    Inicio.setBounds(210,45, 40,50);
    add(Inicio);


    JLabel Escolha = new JLabel("Escolha uma função");
    Escolha.setBounds(170,50, 190,100);
    add(Escolha);

    JComboBox cmbEscolha = new JComboBox<>(new String[]{"Cadastrar Clientes ","Cadastrar Produto", " Cadastrar Pedido"});
    cmbEscolha.setBounds(140,120,190,25);
    add(cmbEscolha);
    }

    
    }

    
    

