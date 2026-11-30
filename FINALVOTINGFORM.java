
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.showMessageDialog;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author daphny deligero
 */
public class FINALVOTINGFORM extends javax.swing.JFrame {

    
    
     String President, Vice_President, Secretary, Treasurer, Auditor, Public_Relation_Officer, Business_Manager, query;
   
    public FINALVOTINGFORM() {
        initComponents();
        
      
    }

  
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        buttonGroup5 = new javax.swing.ButtonGroup();
        buttonGroup6 = new javax.swing.ButtonGroup();
        buttonGroup7 = new javax.swing.ButtonGroup();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        radmanny = new javax.swing.JRadioButton();
        radisko = new javax.swing.JRadioButton();
        radjoseph = new javax.swing.JRadioButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        radedu = new javax.swing.JRadioButton();
        radrobin = new javax.swing.JRadioButton();
        radtito = new javax.swing.JRadioButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        radvilma = new javax.swing.JRadioButton();
        radangel = new javax.swing.JRadioButton();
        radange = new javax.swing.JRadioButton();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        radjoey = new javax.swing.JRadioButton();
        radrichard = new javax.swing.JRadioButton();
        radalfred = new javax.swing.JRadioButton();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        radanjo = new javax.swing.JRadioButton();
        radalma = new javax.swing.JRadioButton();
        radyap = new javax.swing.JRadioButton();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        radaiko = new javax.swing.JRadioButton();
        radraffy = new javax.swing.JRadioButton();
        radnora = new javax.swing.JRadioButton();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        radalden = new javax.swing.JRadioButton();
        radcoco = new javax.swing.JRadioButton();
        radruru = new javax.swing.JRadioButton();
        btnsubmit = new javax.swing.JButton();
        jLabel51 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 116, 56));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 38)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(254, 255, 1));
        jLabel1.setText("VOTING FORM");

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(254, 255, 1));
        jLabel2.setText("FOR PRESIDENT");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design.jpg"))); // NOI18N

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (1).jpg"))); // NOI18N

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (2).jpg"))); // NOI18N

        radmanny.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup1.add(radmanny);
        radmanny.setForeground(new java.awt.Color(255, 255, 255));
        radmanny.setText("MANNY PACQUIAO");
        radmanny.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radmannyActionPerformed(evt);
            }
        });

        radisko.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup1.add(radisko);
        radisko.setForeground(new java.awt.Color(255, 255, 255));
        radisko.setText("ISKO MORENO");
        radisko.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radiskoActionPerformed(evt);
            }
        });

        radjoseph.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup1.add(radjoseph);
        radjoseph.setForeground(new java.awt.Color(255, 255, 255));
        radjoseph.setText("JOSEPH ESTRADA");
        radjoseph.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radjosephActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(254, 255, 1));
        jLabel6.setText("NAME");

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(254, 255, 1));
        jLabel7.setText("NAME");

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(254, 255, 1));
        jLabel8.setText("NAME");

        jLabel9.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(254, 255, 1));
        jLabel9.setText("FOR VICE PRESIDENT");

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (4).jpg"))); // NOI18N

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (5).jpg"))); // NOI18N

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (3).jpg"))); // NOI18N

        radedu.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup2.add(radedu);
        radedu.setForeground(new java.awt.Color(255, 255, 255));
        radedu.setText("EDU MANZANO");
        radedu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radeduActionPerformed(evt);
            }
        });

        radrobin.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup2.add(radrobin);
        radrobin.setForeground(new java.awt.Color(255, 255, 255));
        radrobin.setText("ROBIN PADILLA");
        radrobin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radrobinActionPerformed(evt);
            }
        });

        radtito.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup2.add(radtito);
        radtito.setForeground(new java.awt.Color(255, 255, 255));
        radtito.setText("TITO SOTTO");
        radtito.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radtitoActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(254, 255, 1));
        jLabel13.setText("NAME");

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(254, 255, 1));
        jLabel14.setText("NAME");

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(254, 255, 1));
        jLabel15.setText("NAME");

        jLabel16.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(254, 255, 1));
        jLabel16.setText("FOR SECRETARY");

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (6).jpg"))); // NOI18N

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (7).jpg"))); // NOI18N

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (8).jpg"))); // NOI18N

        jLabel20.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(254, 255, 1));
        jLabel20.setText("NAME");

        jLabel21.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(254, 255, 1));
        jLabel21.setText("NAME");

        jLabel22.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(254, 255, 1));
        jLabel22.setText("NAME");

        radvilma.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup3.add(radvilma);
        radvilma.setForeground(new java.awt.Color(255, 255, 255));
        radvilma.setText("VILMA SANTOS");
        radvilma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radvilmaActionPerformed(evt);
            }
        });

        radangel.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup3.add(radangel);
        radangel.setForeground(new java.awt.Color(255, 255, 255));
        radangel.setText("ANGELIKA DELA CRUZ");
        radangel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radangelActionPerformed(evt);
            }
        });

        radange.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup3.add(radange);
        radange.setForeground(new java.awt.Color(255, 255, 255));
        radange.setText("ANGELU DE LEON");
        radange.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radangeActionPerformed(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(254, 255, 1));
        jLabel23.setText("FOR TREASURER");

        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (9).jpg"))); // NOI18N

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (10).jpg"))); // NOI18N

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (11).jpg"))); // NOI18N

        jLabel27.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(254, 255, 1));
        jLabel27.setText("NAME");

        jLabel28.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(254, 255, 1));
        jLabel28.setText("NAME");

        jLabel29.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(254, 255, 1));
        jLabel29.setText("NAME");

        radjoey.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup4.add(radjoey);
        radjoey.setForeground(new java.awt.Color(255, 255, 255));
        radjoey.setText("JOEY MARQUEZ");
        radjoey.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radjoeyActionPerformed(evt);
            }
        });

        radrichard.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup4.add(radrichard);
        radrichard.setForeground(new java.awt.Color(255, 255, 255));
        radrichard.setText("RICHARD GOMEZ");
        radrichard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radrichardActionPerformed(evt);
            }
        });

        radalfred.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup4.add(radalfred);
        radalfred.setForeground(new java.awt.Color(255, 255, 255));
        radalfred.setText("ALFRED VARGAS");
        radalfred.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radalfredActionPerformed(evt);
            }
        });

        jLabel30.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(254, 255, 1));
        jLabel30.setText("FOR AUDITOR");

        jLabel31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (12).jpg"))); // NOI18N

        jLabel32.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (13).jpg"))); // NOI18N

        jLabel33.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (14).jpg"))); // NOI18N

        jLabel34.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(254, 255, 1));
        jLabel34.setText("NAME");

        jLabel35.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(254, 255, 1));
        jLabel35.setText("NAME");

        jLabel36.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(254, 255, 1));
        jLabel36.setText("NAME");

        radanjo.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup5.add(radanjo);
        radanjo.setForeground(new java.awt.Color(255, 255, 255));
        radanjo.setText("ANJO YLLANA");
        radanjo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radanjoActionPerformed(evt);
            }
        });

        radalma.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup5.add(radalma);
        radalma.setForeground(new java.awt.Color(255, 255, 255));
        radalma.setText("ALMA MORENO");
        radalma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radalmaActionPerformed(evt);
            }
        });

        radyap.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup5.add(radyap);
        radyap.setForeground(new java.awt.Color(255, 255, 255));
        radyap.setText("RICHARD YAP");
        radyap.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radyapActionPerformed(evt);
            }
        });

        jLabel37.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(254, 255, 1));
        jLabel37.setText("FOR PUBLIC RELATION OFFICER");

        jLabel38.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (15).jpg"))); // NOI18N

        jLabel39.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (16).jpg"))); // NOI18N

        jLabel40.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (17).jpg"))); // NOI18N

        jLabel41.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(254, 255, 1));
        jLabel41.setText("NAME");

        jLabel42.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(254, 255, 1));
        jLabel42.setText("NAME");

        jLabel43.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(254, 255, 1));
        jLabel43.setText("NAME");

        radaiko.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup6.add(radaiko);
        radaiko.setForeground(new java.awt.Color(255, 255, 255));
        radaiko.setText("AIKO MELENDEZ");
        radaiko.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radaikoActionPerformed(evt);
            }
        });

        radraffy.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup6.add(radraffy);
        radraffy.setForeground(new java.awt.Color(255, 255, 255));
        radraffy.setText("RAFFY TULFO");
        radraffy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radraffyActionPerformed(evt);
            }
        });

        radnora.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup6.add(radnora);
        radnora.setForeground(new java.awt.Color(255, 255, 255));
        radnora.setText("NORA AUNOR");
        radnora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radnoraActionPerformed(evt);
            }
        });

        jLabel44.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(254, 255, 1));
        jLabel44.setText("FOR BUSINESS MANAGER");

        jLabel45.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (18).jpg"))); // NOI18N

        jLabel46.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (19).jpg"))); // NOI18N

        jLabel47.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (20).jpg"))); // NOI18N

        jLabel48.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(254, 255, 1));
        jLabel48.setText("NAME");

        jLabel49.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(254, 255, 1));
        jLabel49.setText("NAME");

        jLabel50.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel50.setForeground(new java.awt.Color(254, 255, 1));
        jLabel50.setText("NAME");

        radalden.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup7.add(radalden);
        radalden.setForeground(new java.awt.Color(255, 255, 255));
        radalden.setText("ALDEN RICHARDS");
        radalden.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radaldenActionPerformed(evt);
            }
        });

        radcoco.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup7.add(radcoco);
        radcoco.setForeground(new java.awt.Color(255, 255, 255));
        radcoco.setText("COCO MARTIN");
        radcoco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radcocoActionPerformed(evt);
            }
        });

        radruru.setBackground(new java.awt.Color(0, 116, 56));
        buttonGroup7.add(radruru);
        radruru.setForeground(new java.awt.Color(255, 255, 255));
        radruru.setText("RURU MADRID");
        radruru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                radruruActionPerformed(evt);
            }
        });

        btnsubmit.setText("SUBMIT");
        btnsubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsubmitActionPerformed(evt);
            }
        });

        jLabel51.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled design (25).jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel9)
                            .addComponent(jLabel16)
                            .addComponent(jLabel23)
                            .addComponent(jLabel30)
                            .addComponent(jLabel44)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(155, 155, 155)
                                .addComponent(jLabel27))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(radedu)
                                    .addComponent(jLabel37)
                                    .addComponent(radvilma)
                                    .addComponent(radjoey)
                                    .addComponent(radanjo))
                                .addGap(280, 280, 280)
                                .addComponent(radrobin))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(155, 155, 155)
                                        .addComponent(jLabel41)
                                        .addGap(295, 295, 295))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel45)
                                        .addGap(215, 215, 215)))
                                .addComponent(jLabel46))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(127, 127, 127)
                        .addComponent(radmanny)
                        .addGap(274, 274, 274)
                        .addComponent(radisko)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(radjoseph)
                        .addGap(192, 192, 192))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(radtito)
                        .addGap(208, 208, 208))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(27, 27, 27))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(radrichard)
                        .addGap(106, 106, 106))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(498, 498, 498)
                                .addComponent(radangel))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(174, 174, 174)
                                .addComponent(jLabel13)
                                .addGap(346, 346, 346)
                                .addComponent(jLabel14)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(223, 223, 223)
                        .addComponent(jLabel51)
                        .addGap(180, 180, 180))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel15)
                        .addGap(240, 240, 240))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(radange)
                        .addGap(196, 196, 196))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(radalfred)
                        .addGap(199, 199, 199))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(168, 168, 168)
                .addComponent(jLabel48)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel49)
                .addGap(359, 359, 359)
                .addComponent(jLabel50)
                .addGap(228, 228, 228))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12)
                    .addComponent(jLabel5))
                .addGap(166, 166, 166))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel10)
                            .addComponent(jLabel17)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(88, 88, 88)
                        .addComponent(jLabel24))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel31)))
                .addGap(207, 207, 207)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addComponent(jLabel18)
                            .addComponent(jLabel25)
                            .addComponent(jLabel32)
                            .addComponent(jLabel39))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(210, 210, 210)
                                .addComponent(jLabel19)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel26))))
                    .addComponent(jLabel4))
                .addGap(163, 163, 163))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel38)
                                .addGap(595, 595, 595)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel40)
                                    .addComponent(jLabel33)
                                    .addComponent(jLabel47)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(79, 79, 79)
                                .addComponent(jLabel34)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel35)
                                .addGap(359, 359, 359)
                                .addComponent(jLabel36)
                                .addGap(72, 72, 72)))
                        .addGap(164, 164, 164))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(73, 73, 73)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel20)
                                .addGap(349, 349, 349)
                                .addComponent(jLabel21)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel22)
                                .addGap(235, 235, 235))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(348, 348, 348)
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel8)
                                .addGap(237, 237, 237))))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(radalma))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(121, 121, 121)
                                .addComponent(radaiko))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(122, 122, 122)
                                .addComponent(radalden)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(radraffy)
                            .addComponent(radcoco)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnsubmit, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(293, 293, 293)
                        .addComponent(radyap)
                        .addGap(202, 202, 202))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(radnora)
                                .addGap(210, 210, 210))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(radruru)
                                .addGap(194, 194, 194))))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(552, 552, 552)
                .addComponent(jLabel42)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel43)
                .addGap(236, 236, 236))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel28)
                .addGap(361, 361, 361)
                .addComponent(jLabel29)
                .addGap(235, 235, 235))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel51)
                        .addGap(1, 1, 1))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addComponent(jLabel3))
                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel7)
                                .addComponent(jLabel8)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(radmanny)
                            .addComponent(radisko)
                            .addComponent(radjoseph)))
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jLabel12))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel13)
                                .addComponent(jLabel14))
                            .addComponent(jLabel15)))
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(radtito)
                    .addComponent(radedu)
                    .addComponent(radrobin))
                .addGap(5, 5, 5)
                .addComponent(jLabel16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel17)
                            .addComponent(jLabel18)
                            .addComponent(jLabel19))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel20)
                            .addComponent(jLabel21)
                            .addComponent(jLabel22))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(radvilma)
                            .addComponent(radange))
                        .addGap(4, 4, 4)
                        .addComponent(jLabel23))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(215, 215, 215)
                        .addComponent(radangel)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel24)
                    .addComponent(jLabel25)
                    .addComponent(jLabel26))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel28)
                    .addComponent(jLabel29)
                    .addComponent(jLabel27))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(radjoey)
                    .addComponent(radrichard)
                    .addComponent(radalfred))
                .addGap(4, 4, 4)
                .addComponent(jLabel30)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel32, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel33, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel35)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel36)
                        .addComponent(jLabel34)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(radalma)
                    .addComponent(radanjo)
                    .addComponent(radyap))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel37)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel38)
                    .addComponent(jLabel39)
                    .addComponent(jLabel40))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel41)
                    .addComponent(jLabel42)
                    .addComponent(jLabel43))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(radraffy)
                        .addComponent(radaiko))
                    .addComponent(radnora))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel44)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel45)
                    .addComponent(jLabel46)
                    .addComponent(jLabel47))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel49)
                        .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel50))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(radalden)
                    .addComponent(radcoco)
                    .addComponent(radruru))
                .addGap(18, 18, 18)
                .addComponent(btnsubmit, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        jScrollPane2.setViewportView(jPanel1);

        getContentPane().add(jScrollPane2, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnsubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsubmitActionPerformed
    System.out.println("submit btn clicked");
   
      String SUrl, SUser, SPass;
       SUrl = "jdbc:MYSQL://localhost:3306/online_voting_system";
          SUser = "root";
          SPass = "";
          int notFound = 0;
          
          
           if(President == null || Vice_President == null || Secretary == null || Treasurer == null || Auditor == null || Public_Relation_Officer == null || Business_Manager == null) {
        JOptionPane.showMessageDialog(null, "You need to complete the voting");
        return; 
    }
      
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(SUrl, SUser, SPass);
         Statement st = con.createStatement();
        
               
            query = "INSERT INTO votingform(President, Vice_President, Secretary, Treasurer, Auditor, Public_Relation_Officer, Business_Manager)" +
                      "VALUES('"+President+"','"+ Vice_President+"','"+ Secretary+"','"+Treasurer+"','"+Auditor+"','"+Public_Relation_Officer+"','"+Business_Manager+"')";
                   st.execute(query);
                   
                   showMessageDialog(null, "Vote Succesfully!");
        } catch(Exception e){
          System.out.println("Error!" + e.getMessage());
      }
       endvoting endvoting = new endvoting();
      endvoting.setVisible(true);
       endvoting.pack();
      endvoting.setLocationRelativeTo(null);
       this.dispose();
    
    }//GEN-LAST:event_btnsubmitActionPerformed

    private void radmannyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radmannyActionPerformed
    President = radmanny.getText();
    }//GEN-LAST:event_radmannyActionPerformed
    
    private void radiskoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radiskoActionPerformed
    President = radisko.getText();
    }//GEN-LAST:event_radiskoActionPerformed
    
    private void radjosephActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radjosephActionPerformed
  President = radjoseph.getText();
    }//GEN-LAST:event_radjosephActionPerformed

    private void radeduActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radeduActionPerformed
    Vice_President = radedu.getText();
     
    }//GEN-LAST:event_radeduActionPerformed

    private void radrobinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radrobinActionPerformed
   Vice_President = radrobin.getText();
    
    }//GEN-LAST:event_radrobinActionPerformed
    
    private void radtitoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radtitoActionPerformed
    Vice_President = radtito.getText();                
    }//GEN-LAST:event_radtitoActionPerformed

    private void radvilmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radvilmaActionPerformed
   Secretary = radvilma.getText();
                      
    }//GEN-LAST:event_radvilmaActionPerformed

    private void radangelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radangelActionPerformed
    Secretary = radangel.getText();
             
    }//GEN-LAST:event_radangelActionPerformed

    private void radangeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radangeActionPerformed
   Secretary = radange.getText();
    }//GEN-LAST:event_radangeActionPerformed

    private void radjoeyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radjoeyActionPerformed
    Treasurer = radjoey.getText();
           
    }//GEN-LAST:event_radjoeyActionPerformed

    private void radrichardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radrichardActionPerformed
   Treasurer = radrichard.getText();
            
    }//GEN-LAST:event_radrichardActionPerformed

    private void radalfredActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radalfredActionPerformed
    Treasurer = radalfred.getText();
    }//GEN-LAST:event_radalfredActionPerformed

    private void radanjoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radanjoActionPerformed
      Auditor = radanjo.getText();
              
    }//GEN-LAST:event_radanjoActionPerformed

    private void radalmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radalmaActionPerformed
  Auditor = radalma.getText();
             
    }//GEN-LAST:event_radalmaActionPerformed

    private void radyapActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radyapActionPerformed
      Auditor = radyap.getText();
    }//GEN-LAST:event_radyapActionPerformed

    private void radaikoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radaikoActionPerformed
     Public_Relation_Officer = radaiko.getText();
              
    }//GEN-LAST:event_radaikoActionPerformed

    private void radraffyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radraffyActionPerformed
     Public_Relation_Officer = radraffy.getText();
              
    }//GEN-LAST:event_radraffyActionPerformed

    private void radnoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radnoraActionPerformed
     Public_Relation_Officer = radnora.getText();
    }//GEN-LAST:event_radnoraActionPerformed

    private void radaldenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radaldenActionPerformed
   Business_Manager = radalden.getText();
               
    }//GEN-LAST:event_radaldenActionPerformed

    private void radcocoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radcocoActionPerformed
     Business_Manager = radcoco.getText();
              
    }//GEN-LAST:event_radcocoActionPerformed

    private void radruruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_radruruActionPerformed
      Business_Manager = radruru.getText();
    }//GEN-LAST:event_radruruActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FINALVOTINGFORM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FINALVOTINGFORM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FINALVOTINGFORM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FINALVOTINGFORM.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FINALVOTINGFORM().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnsubmit;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.ButtonGroup buttonGroup5;
    private javax.swing.ButtonGroup buttonGroup6;
    private javax.swing.ButtonGroup buttonGroup7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JRadioButton radaiko;
    private javax.swing.JRadioButton radalden;
    private javax.swing.JRadioButton radalfred;
    private javax.swing.JRadioButton radalma;
    private javax.swing.JRadioButton radange;
    private javax.swing.JRadioButton radangel;
    private javax.swing.JRadioButton radanjo;
    private javax.swing.JRadioButton radcoco;
    private javax.swing.JRadioButton radedu;
    private javax.swing.JRadioButton radisko;
    private javax.swing.JRadioButton radjoey;
    private javax.swing.JRadioButton radjoseph;
    private javax.swing.JRadioButton radmanny;
    private javax.swing.JRadioButton radnora;
    private javax.swing.JRadioButton radraffy;
    private javax.swing.JRadioButton radrichard;
    private javax.swing.JRadioButton radrobin;
    private javax.swing.JRadioButton radruru;
    private javax.swing.JRadioButton radtito;
    private javax.swing.JRadioButton radvilma;
    private javax.swing.JRadioButton radyap;
    // End of variables declaration//GEN-END:variables
}
