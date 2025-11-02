package hotelmanagementnewversion;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class PdfExport {
    private String status;
    private String username;
    private String fullname;
    private String email;
    private String idNumber;
    private String phoneNumber;
    private String paymentType;
    private Date checkIn;
    private Date checkOut;
    private long noOfStay;
    private double totalPrice;
    private double payment;
    private double change;
    private String roomType;
    private int roomNo;
    
    public PdfExport(String status, String username, String fullname, String email,
                   String idNumber, String phoneNumber, String paymentType,
                   Date checkIn, Date checkOut, long noOfStay, double totalPrice,
                   double payment, double change, String roomType, int roomNo) {
        this.status = status;
        this.username = username;
        this.fullname = fullname;
        this.email = email;
        this.idNumber = idNumber;
        this.phoneNumber = phoneNumber;
        this.paymentType = paymentType;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.noOfStay = noOfStay;
        this.totalPrice = totalPrice;
        this.payment = payment;
        this.change = change;
        this.roomType = roomType;
        this.roomNo = roomNo;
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
                document.add(new Paragraph(" "));
                document.add(new Paragraph(" "));
                document.add(new Paragraph("Status: " + status));
                document.add(new Paragraph("Username: " + username));
                document.add(new Paragraph("Full name: " + fullname));
                document.add(new Paragraph("Email address: " + email));
                document.add(new Paragraph("ID. Number: " + idNumber));
                document.add(new Paragraph("Phone Number: " + phoneNumber));
                document.add(new Paragraph("Payment Type: " + paymentType));
                document.add(new Paragraph("Check In: " + checkIn));
                document.add(new Paragraph("Check Out: " + checkOut));
                document.add(new Paragraph("No. of Stay: " + noOfStay));
                document.add(new Paragraph("Total Price: " + totalPrice));
                document.add(new Paragraph("Payment: " + payment));
                document.add(new Paragraph("Change: " + change));
                document.add(new Paragraph("Room Type: " + roomType));
                document.add(new Paragraph("Room No: " + roomNo));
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