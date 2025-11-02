/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotelmanagementnewversion;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author jhayr
 */
public class PdfExporter {
    private JTable displayRoomTable;
    private JTextField usernameField;
    private JTextField fullNameField;
    private JTextField emailAddressField;
    private JTextField idNumberField;
    private JTextField phoneNumberField;
    private JComboBox<String> paymentTypeComboBox;
    private JTextField paymentField;
    private double change;
    
    public PdfExporter(JTable displayRoomTable, JTextField usernameField, JTextField fullNameField, JTextField emailAddressField,
                   JTextField idNumberField, JTextField phoneNumberField, JComboBox<String> paymentTypeComboBox, JTextField paymentField, double change) {
        this.displayRoomTable = displayRoomTable;
        this.usernameField = usernameField;
        this.fullNameField = fullNameField;
        this.emailAddressField = emailAddressField;
        this.idNumberField = idNumberField;
        this.phoneNumberField = phoneNumberField;
        this.paymentTypeComboBox = paymentTypeComboBox;
        this.paymentField = paymentField;
        this.change = change;
    }
    
    public void exportPdfButtonActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save PDF");
        fileChooser.setFileFilter(new FileNameExtensionFilter("PDF Files", "pdf"));
        fileChooser.setSelectedFile(new File("room.pdf"));

        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            if (!fileToSave.getAbsolutePath().endsWith(".pdf")) {
                fileToSave = new File(fileToSave + ".pdf");
            }

            Document document = new Document();
            try {
                PdfWriter.getInstance(document, new FileOutputStream(fileToSave));
                document.open();

                com.itextpdf.text.Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
                com.itextpdf.text.Font titleFont1 = FontFactory.getFont(FontFactory.HELVETICA, 15);

                Paragraph title = new Paragraph("SUNRISE HOTEL RESORT", titleFont);  
                Paragraph title1 = new Paragraph("Sunrise Street, Maligaya Park Subdivison, Paranaque, Metro Manila", titleFont1);

                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String currentDateTime = dateFormat.format(new Date());
                com.itextpdf.text.Font dateFont = FontFactory.getFont(FontFactory.HELVETICA, 15);
                Paragraph dateTime = new Paragraph(currentDateTime, dateFont);
                dateTime.setAlignment(Element.ALIGN_CENTER);

                Image image = Image.getInstance("src/image/bg new.png"); // Update with your image path
                image.scaleToFit(100, 100);
                image.setAlignment(Element.ALIGN_CENTER);

                document.add(image);

                title1.setAlignment(Element.ALIGN_CENTER);
                title.setAlignment(Element.ALIGN_CENTER);
                document.add(title);
                document.add(title1);

                document.add(dateTime);

                document.add(new Paragraph("Username: " + usernameField.getText()));
                document.add(new Paragraph("Full name: " + fullNameField.getText()));
                document.add(new Paragraph("Email address: " + emailAddressField.getText()));
                document.add(new Paragraph("ID. Number: " + idNumberField.getText()));
                document.add(new Paragraph("Phone Number: " + phoneNumberField.getText()));
                document.add(new Paragraph("Payment Type: " + paymentTypeComboBox.getSelectedItem().toString()));
                
                document.add(new Paragraph(" "));
                document.add(new Paragraph(" "));

                PdfPTable table = new PdfPTable(displayRoomTable.getColumnCount());
                table.setWidthPercentage(100);

                for (int i = 0; i < displayRoomTable.getColumnCount(); i++) {
                    PdfPCell headerCell = new PdfPCell(new Paragraph(displayRoomTable.getColumnName(i)));
                    headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    table.addCell(headerCell);
                }

                for (int rows = 0; rows < displayRoomTable.getRowCount(); rows++) {
                    for (int cols = 0; cols < displayRoomTable.getColumnCount(); cols++) {
                        PdfPCell dataCell = new PdfPCell(new Paragraph(displayRoomTable.getValueAt(rows, cols).toString()));
                        dataCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                        table.addCell(dataCell);
                    }
                }

                document.add(table);

                document.add(new Paragraph(" "));
                document.add(new Paragraph(" "));

                document.add(new Paragraph("Payment: " + paymentField.getText()));
                document.add(new Paragraph("Change: " + change));
                document.add(new Paragraph(" "));
                document.add(new Paragraph(" "));

                com.itextpdf.text.Font feedbackFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);

                Paragraph feedback = new Paragraph("We love to hear your feedback please email us at", feedbackFont);
                Paragraph email = new Paragraph("sunrisehotel@gmail.com", feedbackFont);

                feedback.setAlignment(Element.ALIGN_CENTER);
                email.setAlignment(Element.ALIGN_CENTER);

                document.add(feedback);
                document.add(email);

                JOptionPane.showMessageDialog(null, "PDF saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (DocumentException | IOException e) {
                e.printStackTrace();
            } finally {
                document.close();
            }
        }
    }
}
