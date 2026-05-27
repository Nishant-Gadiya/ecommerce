/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.Box;
import javax.swing.ImageIcon;
import model.CurrentUser;

import dao.CartDAO;

import dao.ProductDAO;
import java.sql.ResultSet;
/**
 *
 * @author Bhavna
 */
public class CustomerDashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CustomerDashboard.class.getName());

    /**
     * Creates new form CustomerDashboard
     */
    public CustomerDashboard() {

    initComponents();
    lblUser.setText(
        "Welcome, " +
        CurrentUser.userName
);
    setExtendedState(
    javax.swing.JFrame.MAXIMIZED_BOTH
);

    jScrollPane1.getVerticalScrollBar()
            .setUnitIncrement(25);

    productsPanel.setLayout(
        new java.awt.GridLayout(
            0,
            3,
            20,
            20
        )
    );

   
    java.awt.EventQueue.invokeLater(() -> {
    loadProducts();
});
    productsPanel.revalidate();
    productsPanel.repaint();
}

    
    
    public void loadProducts(){

    try {

        ProductDAO dao = new ProductDAO();

        ResultSet rs =
                dao.getAllProducts();

        while(rs.next()){
            createProductCard(rs);
        }

        productsPanel.revalidate();
        productsPanel.repaint();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    public void searchProducts(String keyword){

    productsPanel.removeAll();

    try {

        ProductDAO dao =
                new ProductDAO();

        java.sql.ResultSet rs =
                dao.getAllProducts();

        boolean found = false;

        while(rs.next()){

            String productName =
                    rs.getString("name");

            if(productName.toLowerCase()
                    .contains(keyword.toLowerCase())){

                found = true;

                createProductCard(rs);
            }
        }

        if(!found){

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Currently Not Available"
            );

            loadProducts();
        }

        productsPanel.revalidate();

        productsPanel.repaint();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    public void createProductCard(
        java.sql.ResultSet rs
){

    try {

        String productName =
                rs.getString("name");

        double productPrice =
                rs.getDouble("price");

        int stock =
                rs.getInt("stock");

        String imagePath =
                rs.getString("image_path");

        JPanel card = new JPanel();

        card.setPreferredSize(
    new java.awt.Dimension(220,340)
);

        card.setBackground(java.awt.Color.WHITE);

        card.setBorder(
            javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(
                    new java.awt.Color(220,220,220)
                ),
                javax.swing.BorderFactory.createEmptyBorder(
                    10,10,10,10
                )
            )
        );

        card.setLayout(
            new javax.swing.BoxLayout(
                card,
                javax.swing.BoxLayout.Y_AXIS
            )
        );

        JLabel imageLabel = new JLabel();

        ImageIcon icon = new ImageIcon(
            new ImageIcon(
                getClass().getResource(imagePath)
            ).getImage().getScaledInstance(
                150,
                150,
                java.awt.Image.SCALE_SMOOTH
            )
        );

        imageLabel.setIcon(icon);

        imageLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel nameLabel =
                new JLabel(productName);

        nameLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel priceLabel =
                new JLabel("₹" + productPrice);

        priceLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel stockLabel =
        new JLabel(" ");

stockLabel.setAlignmentX(
        CENTER_ALIGNMENT
);

        stockLabel.setAlignmentX(
                CENTER_ALIGNMENT
        );

        if(stock == 1){

            stockLabel.setText(
                    "Only 1 Left!"
            );

            stockLabel.setForeground(
                    java.awt.Color.RED
            );
        }

        JButton btn =
                new JButton("Add To Cart");

        btn.setAlignmentX(CENTER_ALIGNMENT);

        if(stock == 0){
            stockLabel.setText(
        "Out Of Stock"
);

stockLabel.setForeground(
        java.awt.Color.RED
);

            btn.setText("Out Of Stock");

            btn.setEnabled(false);
        }

        btn.addActionListener(e -> {

            CartDAO dao =
                    new CartDAO();

            boolean status =
                    dao.addToCart(
                            productName,
                            productPrice
                    );

            if(status){

                javax.swing.JOptionPane.showMessageDialog(
                        null,
                        productName +
                        " Added To Cart"
                );
            }
        });

        card.add(Box.createVerticalStrut(15));

        card.add(imageLabel);

        card.add(Box.createVerticalStrut(10));

        card.add(nameLabel);

        card.add(Box.createVerticalStrut(5));

        card.add(priceLabel);

        card.add(Box.createVerticalStrut(5));

        card.add(stockLabel);

        card.add(Box.createVerticalStrut(10));

        card.add(btn);
        card.add(Box.createVerticalGlue());

        productsPanel.add(card);

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jTextField1 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        lblUser = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        productsPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Nestora");

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));

        jButton1.setBackground(new java.awt.Color(0, 51, 51));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 204, 0));
        jButton1.setText("nestora");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jPanel2.setBackground(new java.awt.Color(0, 0, 51));

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Book", "Health", "Home Essentials", "Electronics", "Men's Fashion", "Women's Fashion" }));
        jComboBox2.addActionListener(this::jComboBox2ActionPerformed);

        jButton2.setBackground(new java.awt.Color(0, 0, 51));
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Search");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 674, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jComboBox2)
                    .addComponent(jTextField1))
                .addContainerGap())
        );

        btnLogout.setBackground(new java.awt.Color(0, 0, 51));
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Log out");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        jButton3.setBackground(new java.awt.Color(0, 0, 51));
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Cart");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        lblUser.setBackground(new java.awt.Color(51, 51, 51));
        lblUser.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblUser.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(85, 85, 85)
                .addComponent(lblUser, javax.swing.GroupLayout.DEFAULT_SIZE, 227, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jButton3)
                .addGap(18, 18, 18)
                .addComponent(btnLogout)
                .addGap(32, 32, 32))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        productsPanel.setLayout(new java.awt.GridLayout(1, 3, 20, 20));
        jScrollPane1.setViewportView(productsPanel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 552, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        
     String keyword =
            jTextField1.getText();

    searchProducts(keyword);

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        productsPanel.removeAll();

    loadProducts();

    jTextField1.setText("");

    productsPanel.revalidate();

    productsPanel.repaint();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
new LoginFrame().setVisible(true);

this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        CartFrame cart = new CartFrame();

cart.setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(CustomerDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new CustomerDashboard().setVisible(true));
    }
    
    public void refreshProducts(){

    productsPanel.removeAll();

    loadProducts();

    productsPanel.revalidate();

    productsPanel.repaint();
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel productsPanel;
    // End of variables declaration//GEN-END:variables
}

