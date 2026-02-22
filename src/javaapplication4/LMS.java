/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package javaapplication4;
import java.sql.*;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javaapplication4.DB_Connector;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author NCGC
 */
public class LMS extends javax.swing.JFrame {
private void loadBooks() {
        String[] columns = {"ID", "Title", "Author", "Year"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        try (Connection conn = DB_Connector.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM books");
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("IdBooks"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getInt("year")
                };
                model.addRow(row);
            }
            jTable1.setModel(model); // Set model to the actual JTable
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void addBook() {
  String titleText = Title.getText();
    String authorText = Author.getText();
    String yearRaw = Year.getText();

    // 2. Validation: Check if fields are empty
    if (titleText.isEmpty() || authorText.isEmpty() || yearRaw.isEmpty()) {
        JOptionPane.showMessageDialog(this, "All fields are required!");
        return;
    }

    // 3. Validation: Check if Year is a valid number
    int yearVal;
    try {
        yearVal = Integer.parseInt(yearRaw);
        int currentYear = java.time.Year.now().getValue();
        
        if (yearVal < 1000 || yearVal > currentYear + 1) { // +1 for upcoming releases
            JOptionPane.showMessageDialog(this, "Please enter a realistic year (1000 - " + (currentYear + 1) + ")");
            return;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Year must be a number!");
        return;
    }

    // 4. Database Action
    try (Connection conn = DB_Connector.getConnection()) {
        PreparedStatement stmt = conn.prepareStatement("INSERT INTO books (title, author, year) VALUES (?, ?, ?)");
        stmt.setString(1, titleText);
        stmt.setString(2, authorText);
        stmt.setInt(3, yearVal); // Now this works because yearVal is validated!
        
        stmt.executeUpdate();
        JOptionPane.showMessageDialog(this, "Book added!");
        clearFields();
        loadBooks();
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
    }
}
    

    private void deleteBook() {
        String idText = Search.getText();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter the Book ID in the Search box to delete.");
            return;
        }
        try (Connection conn = DB_Connector.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM books WHERE IdBooks = ?");
            stmt.setInt(1, Integer.parseInt(idText));
            int deleted = stmt.executeUpdate();
            if (deleted > 0) {
                JOptionPane.showMessageDialog(this, "Book deleted!");
                Search.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Book ID not found.");
            }
            loadBooks();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter a numeric ID.");
        }
    }
    private void updateBook() {
        String idText = Search.getText();
        if (idText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a book from the table first.");
            return;
        }
        try (Connection conn = DB_Connector.getConnection()) {
            String sql = "UPDATE books SET title = ?, author = ?, year = ? WHERE IdBooks = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, Title.getText());
            stmt.setString(2, Author.getText());
            stmt.setInt(3, Integer.parseInt(Year.getText()));
            stmt.setInt(4, Integer.parseInt(idText));

            int rowsUpdated = stmt.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, "Book updated!");
                loadBooks();
                clearFields();
                Search.setText("");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: Check your inputs.");
        }
    }

    private void clearFields() {
        Title.setText("");
        Author.setText("");
        Year.setText("");
    }

    public LMS() {
        initComponents();
        // Design Tweaks
        Search.putClientProperty("JTextField.placeholderText", "Search or enter ID to delete...");
        Search.putClientProperty("JTextField.showClearButton", true); // Adds an 'X' to clear search
        Search.putClientProperty("JTextField.placeholderText", "🔍 Search by Title or Author...");
        jButton1.putClientProperty("JButton.buttonType", "roundRect");
        jButton2.putClientProperty("JButton.buttonType", "roundRect");
        
        loadBooks();
        jTable1.setShowGrid(true);
    jTable1.setGridColor(new java.awt.Color(230, 230, 230)); // Light gray grid
    jTable1.setRowHeight(25); // Gives the text some breathing room
    jTable1.setSelectionBackground(new java.awt.Color(100, 150, 255)); // Nicer selection color
    
    loadBooks();
    jTable1.getColumnModel().getColumn(0).setPreferredWidth(50);
// Set Title column to be wide
jTable1.getColumnModel().getColumn(1).setPreferredWidth(200);
}
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel11 = new javax.swing.JPanel();
        LMS1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Title = new javax.swing.JTextField();
        Author = new javax.swing.JTextField();
        Year = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        BooksTable = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        Search = new javax.swing.JTextField();
        BSearch = new javax.swing.JButton();
        Update = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel11.setPreferredSize(new java.awt.Dimension(500, 400));
        jPanel11.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jPanel11AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });

        LMS1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        LMS1.setText("Library Management System");
        LMS1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Title");
        jLabel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Author");
        jLabel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Year");
        jLabel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        Title.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TitleActionPerformed(evt);
            }
        });

        Author.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AuthorActionPerformed(evt);
            }
        });

        jButton1.setText("Add Book");
        jButton1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Delete Book");
        jButton2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        BooksTable.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        BooksTable.setViewportBorder(javax.swing.BorderFactory.createEtchedBorder());
        BooksTable.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                BooksTableAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Title", "Author", "Year"
            }
        ));
        jTable1.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jTable1AncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        BooksTable.setViewportView(jTable1);

        Search.setEditable(false);
        Search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                SearchKeyReleased(evt);
            }
        });

        BSearch.setText("Search");
        BSearch.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        BSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BSearchActionPerformed(evt);
            }
        });

        Update.setText("Update Books");
        Update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(146, 146, 146)
                .addComponent(LMS1, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(108, Short.MAX_VALUE))
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel11Layout.createSequentialGroup()
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(BSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 60, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(Search)
                                    .addComponent(Title, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)
                                    .addComponent(Author, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)
                                    .addComponent(Year, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)))))
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(Update)
                        .addGap(61, 61, 61)))
                .addComponent(BooksTable, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                .addGap(5, 5, 5))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(LMS1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Search, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Title, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Author, javax.swing.GroupLayout.DEFAULT_SIZE, 28, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Year, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Update, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE))
                    .addComponent(BooksTable, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(50, 50, 50))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, 517, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jPanel11AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jPanel11AncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel11AncestorAdded

    private void TitleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TitleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TitleActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
addBook() ;       

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
   deleteBook();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void AuthorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AuthorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AuthorActionPerformed

    private void BSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BSearchActionPerformed
      SearchKeyReleased(null);
    }//GEN-LAST:event_BSearchActionPerformed

    private void SearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SearchKeyReleased
  String searchData = Search.getText();
    String[] columns = {"ID", "Title", "Author", "Year"};
    DefaultTableModel model = new DefaultTableModel(columns, 0);

    try (Connection conn = DB_Connector.getConnection()) {
        // Improved SQL: Searches title, author, and year simultaneously
        String query = "SELECT * FROM books WHERE LOWER(title) LIKE LOWER(?) "
                     + "OR LOWER(author) LIKE LOWER(?) "
                     + "OR CAST(year AS CHAR) LIKE ?";
        
        PreparedStatement pst = conn.prepareStatement(query);
        pst.setString(1, "%" + searchData + "%");
        pst.setString(2, "%" + searchData + "%");
        pst.setString(3, "%" + searchData + "%");
        
        ResultSet rs = pst.executeQuery();
        while(rs.next()){
            Object[] row = {
                rs.getInt("IdBooks"), 
                rs.getString("title"), 
                rs.getString("author"), 
                rs.getInt("year")
            };
            model.addRow(row);
        }
        jTable1.setModel(model);
        
        // UI Polish: Ensure table columns look good after refresh
        jTable1.setFillsViewportHeight(true);
        
    } catch (Exception e) {
        e.printStackTrace();
    }

    }//GEN-LAST:event_SearchKeyReleased

    private void jTable1AncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jTable1AncestorAdded
        // Create column headers
    String[] columns = {"ID", "Title", "Author", "Year"};
    javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(columns, 0);

    try (Connection conn = DB_Connector.getConnection()) {
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM books");
        
        while (rs.next()) {
            // Add each database row to the table model
            Object[] row = {
                rs.getInt("IdBooks"),
                rs.getString("title"),
                rs.getString("author"),
                rs.getInt("year")
            };
            model.addRow(row);
        }
        // Set the model to your JTable
        jTable1.setModel(model);
        
    } catch (Exception ex) {
        ex.printStackTrace();
    }

    }//GEN-LAST:event_jTable1AncestorAdded

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
      int row = jTable1.getSelectedRow();
        Search.setText(jTable1.getValueAt(row, 0).toString());
        Title.setText(jTable1.getValueAt(row, 1).toString());
        Author.setText(jTable1.getValueAt(row, 2).toString());
        Year.setText(jTable1.getValueAt(row, 3).toString());
    }//GEN-LAST:event_jTable1MouseClicked

    private void BooksTableAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_BooksTableAncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_BooksTableAncestorAdded

    private void UpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateActionPerformed
        updateBook();
    }//GEN-LAST:event_UpdateActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
   java.awt.EventQueue.invokeLater(() -> {
        new LMS().setVisible(true);
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Author;
    private javax.swing.JButton BSearch;
    private javax.swing.JScrollPane BooksTable;
    private javax.swing.JLabel LMS1;
    private javax.swing.JTextField Search;
    private javax.swing.JTextField Title;
    private javax.swing.JButton Update;
    private javax.swing.JTextField Year;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
