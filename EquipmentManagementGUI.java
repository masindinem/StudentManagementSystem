package ac.za.tut.aop;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import java.sql.*;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class EquipmentManagementGUI extends JFrame {

    private Connection conn;
    private JTextField tfEquipmentId;
    private JTextField tfName;
    private JTextField tfDepartment;
    private JTextField tfPurchaseDate;
    private JTextField tfPrice;

    private JComboBox<String> cmbCondition;
    private JCheckBox ckbInUse;

    private JButton btnAdd;
    private JButton btnView;
    private JButton btnLoadSelected;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnExit;
    private JButton btnConnect;
    private JLabel lblStatus;

    private JTable tblEquipment;
    private DefaultTableModel tableModel;

    private Connection connection;

    public EquipmentManagementGUI() {

        setTitle("Equipment Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 500);
        setLocationRelativeTo(null);

        // ---------------------------------------------------------
        // Header
        // ---------------------------------------------------------

        JLabel lblTitle = new JLabel("Equipment Management System");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(new Color(43, 54, 61));
        pnlHeader.setPreferredSize(new Dimension(0, 42));
        pnlHeader.add(lblTitle, BorderLayout.CENTER);

        // ---------------------------------------------------------
        // Equipment Details
        // ---------------------------------------------------------

        JPanel pnlDetails = new JPanel(new GridLayout(2, 4, 6, 8));
        pnlDetails.setBorder(
                BorderFactory.createTitledBorder("Equipment Details"));

        // Equipment ID
        JPanel pnlId = new JPanel(new BorderLayout(0, 5));

        JLabel lblEquipmentId = new JLabel("Equipment ID:");
        tfEquipmentId = new JTextField("Generated or selected ID");
        tfEquipmentId.setEditable(false);

        pnlId.add(lblEquipmentId, BorderLayout.NORTH);
        pnlId.add(tfEquipmentId, BorderLayout.CENTER);

        // Name
        JPanel pnlName = new JPanel(new BorderLayout(0, 5));

        JLabel lblName = new JLabel("Name:");
        tfName = new JTextField("Equipment name");

        pnlName.add(lblName, BorderLayout.NORTH);
        pnlName.add(tfName, BorderLayout.CENTER);

        // Department
        JPanel pnlDepartment = new JPanel(new BorderLayout(0, 5));

        JLabel lblDepartment = new JLabel("Department:");
        tfDepartment = new JTextField("Department name");

        pnlDepartment.add(lblDepartment, BorderLayout.NORTH);
        pnlDepartment.add(tfDepartment, BorderLayout.CENTER);

        // Purchase Date
        JPanel pnlPurchaseDate = new JPanel(new BorderLayout(0, 5));

        JLabel lblPurchaseDate = new JLabel("Purchase Date:");
        tfPurchaseDate = new JTextField("yyyy-MM-dd");

        pnlPurchaseDate.add(lblPurchaseDate, BorderLayout.NORTH);
        pnlPurchaseDate.add(tfPurchaseDate, BorderLayout.CENTER);

        // Condition
        JPanel pnlCondition = new JPanel(new BorderLayout(0, 5));

        JLabel lblCondition = new JLabel("Condition:");
        cmbCondition = new JComboBox<>(
                new String[]{"New", "Used", "Damaged"});

        pnlCondition.add(lblCondition, BorderLayout.NORTH);
        pnlCondition.add(cmbCondition, BorderLayout.CENTER);

        // In Use
        JPanel pnlInUse = new JPanel(new BorderLayout(0, 5));

        JLabel lblInUse = new JLabel("In Use:");
        ckbInUse = new JCheckBox("Currently in use");
        ckbInUse.setOpaque(false);

        pnlInUse.add(lblInUse, BorderLayout.NORTH);
        pnlInUse.add(ckbInUse, BorderLayout.CENTER);

        // Price
        JPanel pnlPrice = new JPanel(new BorderLayout(0, 5));

        JLabel lblPrice = new JLabel("Price:");
        tfPrice = new JTextField("0.00");

        pnlPrice.add(lblPrice, BorderLayout.NORTH);
        pnlPrice.add(tfPrice, BorderLayout.CENTER);

        // Status
        JPanel pnlStatus = new JPanel(new BorderLayout(0, 5));

        JLabel lblStatusTitle = new JLabel("Status:");

        lblStatus = new JLabel("Connected to labData");
        lblStatus.setOpaque(true);
        lblStatus.setBackground(new Color(232, 245, 236));
        lblStatus.setForeground(new Color(20, 100, 60));
        lblStatus.setBorder(
                BorderFactory.createLineBorder(new Color(160, 190, 170)));
        lblStatus.setHorizontalAlignment(SwingConstants.LEFT);

        pnlStatus.add(lblStatusTitle, BorderLayout.NORTH);
        pnlStatus.add(lblStatus, BorderLayout.CENTER);

        pnlDetails.add(pnlId);
        pnlDetails.add(pnlName);
        pnlDetails.add(pnlDepartment);
        pnlDetails.add(pnlPurchaseDate);

        pnlDetails.add(pnlCondition);
        pnlDetails.add(pnlInUse);
        pnlDetails.add(pnlPrice);
        pnlDetails.add(pnlStatus);

        // ---------------------------------------------------------
        // Buttons
        // ---------------------------------------------------------

        btnView = new JButton("View All");
        btnAdd = new JButton("Add");
        btnLoadSelected = new JButton("Load Selected");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear Form");
        btnExit = new JButton("Exit");
         btnConnect = new JButton("Connect");
        JPanel pnlButtons = new JPanel(new FlowLayout(
                FlowLayout.CENTER, 10, 8));
          
        pnlButtons.add(btnConnect);
        pnlButtons.add(btnView);
        pnlButtons.add(btnAdd);
        pnlButtons.add(btnLoadSelected);
        pnlButtons.add(btnUpdate);
        pnlButtons.add(btnDelete);
        pnlButtons.add(btnClear);
        pnlButtons.add(btnExit);

        // ---------------------------------------------------------
        // JTable
        // ---------------------------------------------------------

        tableModel = new DefaultTableModel(
                new Object[]{
                    "ID",
                    "Name",
                    "Department",
                    "Purchase Date",
                    "Condition",
                    "In Use",
                    "Price"
                },
                0
        );

        tblEquipment = new JTable(tableModel);

        // Prevent editing of JTable cells
        tblEquipment.setDefaultEditor(Object.class, null);

        JScrollPane spEquipment = new JScrollPane(tblEquipment);

        // ---------------------------------------------------------
        // Table footer message
        // ---------------------------------------------------------

        JLabel lblRemainingRecords = new JLabel(
                "Remaining records loaded from APP.LAB_EQUIPMENT");

        lblRemainingRecords.setHorizontalAlignment(SwingConstants.CENTER);
        lblRemainingRecords.setFont(
                new Font("Arial", Font.ITALIC, 12));

        // ---------------------------------------------------------
        // Center panel
        // ---------------------------------------------------------

        JPanel pnlTableArea = new JPanel(new BorderLayout());

        pnlTableArea.add(pnlButtons, BorderLayout.NORTH);
        pnlTableArea.add(spEquipment, BorderLayout.CENTER);
        pnlTableArea.add(lblRemainingRecords, BorderLayout.SOUTH);

        // ---------------------------------------------------------
        // Main panel
        // ---------------------------------------------------------

        JPanel pnlMain = new JPanel(new BorderLayout(8, 8));
        pnlMain.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));

        pnlMain.add(pnlDetails, BorderLayout.NORTH);
        pnlMain.add(pnlTableArea, BorderLayout.CENTER);

        // ---------------------------------------------------------
        // Add main sections to JFrame
        // ---------------------------------------------------------

        add(pnlHeader, BorderLayout.NORTH);
        add(pnlMain, BorderLayout.CENTER);

        // ---------------------------------------------------------
        // Register listeners
        // ---------------------------------------------------------

        btnView.addActionListener(new BtnViewClickListener());
        btnAdd.addActionListener(new BtnAddClickListener());
        btnLoadSelected.addActionListener(
                new BtnLoadSelectedClickListener());
        btnUpdate.addActionListener(new BtnUpdateClickListener());
        btnDelete.addActionListener(new BtnDeleteClickListener());
        btnClear.addActionListener(new BtnClearClickListener());
        btnExit.addActionListener(new BtnExitClickListener());
        btnConnect.addActionListener(new BtnConnectClickListener());
    }
    
    
    private class BtnConnectClickListener implements ActionListener {

    @Override
    public void actionPerformed(ActionEvent e) {

        // TODO: Connect to the database and update the connection status.
        String url= "jdbc:derby://localhost:1527/LabDB";
        String username="app";
        String password="app";
        
        try{
            conn=DriverManager.getConnection(url,username,password);
            
            if(conn!=null || !conn.isClosed()){
                
                lblStatus.setText("Connected to labData ");
                btnConnect.setEnabled(false);
            }}catch(SQLException ex){
                    JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        
        
    }
}}

    // =============================================================
    // View All listener
    // =============================================================

    private class BtnViewClickListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            // TODO: Display all equipment records in the table.
                 tableModel.setRowCount(0);

            String sql="SELECT EQUIPMENT_ID, NAME, DEPARTMENT, PURCHASE_DATE, CONDITION, IN_USE, PRICE "
                    +"FROM APP.LAB_EQUIPMENT "
                    +"ORDER BY EQUIPMENT_ID";
            try{
                int rowCount=0;
                Statement st=conn.createStatement();
                ResultSet rs=st.executeQuery(sql);
                
                while(rs.next()){
                   Object[] row= {
                       
                     rs.getInt("EQUIPMENT_ID"),
                     rs.getString("NAME"),
                     rs.getString("DEPARTMENT"),
                     rs.getDate("PURCHASE_DATE"),
                     rs.getString("CONDITION"),
                     rs.getBoolean("IN_USE"),
                     rs.getDouble("PRICE")
                   };
                   tableModel.addRow(row);
                   rowCount++;
                   
                   lblStatus.setText(rowCount+" Records displayed");
                }
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(rootPane, ex.getMessage());
        }
    }}

    // =============================================================
    // Add listener
    // =============================================================

    private class BtnAddClickListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            // TODO: Add a new equipment record using the form fields.
            
            //retrieve values
            String name=tfName.getText().trim();
            String department=tfDepartment.getText().trim();
            String dateText=tfPurchaseDate.getText().trim();
            String condition=(String) cmbCondition.getSelectedItem();
            boolean inUse=ckbInUse.isSelected();
            String priceText=tfPrice.getText().trim();
            
            //validate 
      if(name.isEmpty() || department.isEmpty() ||dateText.isEmpty()|| priceText.isEmpty()){
            JOptionPane.showMessageDialog(rootPane, "Complete all required fields.");
            return;
            }
      try{
          LocalDate purchaseDate=LocalDate.parse(dateText);
          java.sql.Date sqlDate= java.sql.Date.valueOf(purchaseDate);
          double price=Double.parseDouble(priceText);
          //check if price is not negetive
          if(price<0){
              JOptionPane.showMessageDialog(rootPane, "Price cannot be negetive");
              return;
          }
          
          String sql="INSERT INTO APP.LAB_EQUIPMENT "
                  +"(NAME, DEPARTMENT, PURCHASE_DATE, CONDITION, IN_USE, PRICE) "
                  +"VALUES(?, ?, ?, ?, ?, ?)";
          try{
              PreparedStatement ps=conn.prepareStatement(sql);
              
              ps.setString(1, name);
              ps.setString(2, department);
              ps.setDate(3, sqlDate);
              ps.setString(4, condition);
              ps.setBoolean(5, inUse);
              ps.setDouble(6, price);
              
              int rowCount=ps.executeUpdate();
              if(rowCount==1){
                  lblStatus.setText("Equipment added succsessfully");
                  btnView.doClick();
                  btnClear.doClick();
              }
          
      }catch(SQLException ex){
             JOptionPane.showMessageDialog(rootPane,"Database error "+ex.getMessage());
      }
      }catch(DateTimeParseException ex){
          JOptionPane.showMessageDialog(rootPane, "Enter date as yyyy-MM-dd");
      }}}

    // =============================================================
    // Load Selected listener
    // =============================================================

    private class BtnLoadSelectedClickListener
            implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            // TODO: Load the selected equipment record into the form.
   
     //This listener performs no database query. It copies the selected visible row into the controls.
     
 int selectedRow = tblEquipment.getSelectedRow();        
         if(selectedRow==-1){
             JOptionPane.showMessageDialog(rootPane, "Select a table row first");
         }
        tfEquipmentId.setText(tableModel.getValueAt(selectedRow, 0).toString());
        tfName.setText(tableModel.getValueAt(selectedRow, 1).toString());
        tfDepartment.setText(tableModel.getValueAt(selectedRow, 2).toString());
        tfPurchaseDate.setText(tableModel.getValueAt(selectedRow, 3).toString());
        cmbCondition.setSelectedItem(tableModel.getValueAt(selectedRow, 4).toString());
        ckbInUse.setSelected((Boolean) tableModel.getValueAt(selectedRow, 5));
        tfPrice.setText(tableModel.getValueAt(selectedRow, 6).toString());

        lblStatus.setText("Selected record loaded into form."); 
        }
    }

    // =============================================================
    // Update listener
    // =============================================================

    private class BtnUpdateClickListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            // TODO: Update the selected equipment record.
            
            //follows same pattern as add but include equipment_id
        
            if(tfEquipmentId.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(rootPane, "Load a selected item first");
           return;
            }
            
            //retrieves values
            int equipmentId=Integer.parseInt(tfEquipmentId.getText().trim());
            String name=tfName.getText().trim();
            String dept=tfDepartment.getText().trim();
            LocalDate date=LocalDate.parse(tfPurchaseDate.getText().trim());
            String condition=cmbCondition.getSelectedItem().toString();
            Boolean inuse=ckbInUse.isSelected();
            Double price=Double.parseDouble(tfPrice.getText().trim());
            
            
            int option =JOptionPane.showConfirmDialog(rootPane, "Update equipment ID "
                +    equipmentId + "?","Confirm Update", JOptionPane.YES_NO_OPTION);
            
            
            if(option!=JOptionPane.YES_NO_OPTION){
                return;
            }
            
                String sql="UPDATE APP.LAB_EQUIPMENT "
                        +"SET NAME = ?, DEPARTMENT = ?, PURCHASE_DATE = ?, CONDITION = ?, IN_USE = ?, PRICE = ? "
                        +"WHERE EQUIPMENT_ID = ? ";
            
                try{
                    PreparedStatement ps= conn.prepareStatement(sql);
              ps.setString(1, name);
              ps.setString(2, dept);
              ps.setDate(3, java.sql.Date.valueOf(date)) ;
              ps.setString(4, condition);
              ps.setBoolean(5, inuse);
              ps.setDouble(6, price);
              ps.setInt(7, equipmentId);
              
              int rowCount=ps.executeUpdate();
              
              if(rowCount==1){
                  lblStatus.setText("Equipment added successfully.");
                  
              
              btnView.doClick();
              btnClear.doClick();
                  }
                }catch(SQLException ex){
      JOptionPane.showMessageDialog(rootPane, ex.getMessage());
     
                }
    }}

    // =============================================================
    // Delete listener
    // =============================================================

    private class BtnDeleteClickListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            // TODO: Delete the selected equipment record.
            //The Delete listener requires the selected ID and user confirmation.
            
            if(tfEquipmentId.getText().trim().isEmpty()){
             JOptionPane.showMessageDialog(rootPane, "Load a selected item first");
           return;   
            }
            int equipmentId=Integer.parseInt(tfEquipmentId.getText().trim());
            int option=JOptionPane.showConfirmDialog(rootPane, "Delete equipment Id "+equipmentId+"?","Confirm Delete",JOptionPane.YES_NO_OPTION);
           
            if(option!=JOptionPane.YES_OPTION){
                return;
            }
            String sql="DELETE FROM APP.LAB_EQUIPMENT "
                    +"WHERE EQUIPMENT_ID = ?";
            try{
                PreparedStatement ps=conn.prepareStatement(sql);
                ps.setInt(1, equipmentId);
                int rowCount=ps.executeUpdate();
                
                if(rowCount==1){
                 lblStatus.setText("Equipment deleted successfully");
                 btnView.doClick();
                 btnClear.doClick();
                }else{
      lblStatus.setText("No Equipment deleted");
   
                }
            }
catch(SQLException ex){
             JOptionPane.showMessageDialog(rootPane,ex.getMessage());
                        }
            
        }
    }

    // =============================================================
    // Clear listener
    // =============================================================

    private class BtnClearClickListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            // TODO: Clear the equipment form fields.
            
        tfEquipmentId.setText("");
        tfName.setText("");
        tfDepartment.setText("");
        tfPurchaseDate.setText("");
        cmbCondition.setSelectedItem("New");
        ckbInUse.setSelected(false);
        tfPrice.setText("");
        tblEquipment.clearSelection();

        lblStatus.setText("Form cleared.");

        }
    }

    // =============================================================
    // Exit listener
    // =============================================================

    private class BtnExitClickListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            // TODO: Close the Equipment Management System window.
            try{
          if(conn!=null && !conn.isClosed()) {
       conn.close();
}}catch(SQLException ex){
             JOptionPane.showMessageDialog(rootPane,ex.getMessage());
                        }
            System.exit(0);
        }
    }

    // =============================================================
    // Main method
    // =============================================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {

                new EquipmentManagementGUI().setVisible(true);
            }
        });
    }
}