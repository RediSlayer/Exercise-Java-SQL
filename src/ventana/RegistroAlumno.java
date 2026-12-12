package ventana;

import java.io.FileOutputStream;
import java.sql.*;
import javax.swing.*;
import javax.swing.filechooser.FileSystemView;
import java.awt.*;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class RegistroAlumno extends JFrame {
    private JLabel labelNombre, labelAños, labelBuscarAlumno, labelEncontrado;
    private JTextField nb, yo, id_alumno;
    private JButton registrar, modificar, eliminar, buscar, generarReporte;

    public RegistroAlumno() {
        setLayout(null);
        setTitle("Registro de Alumnos");
        setSize(420, 340);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Nombre
        labelNombre = new JLabel("Nombre:");
        labelNombre.setBounds(20, 15, 100, 25);
        add(labelNombre);

        nb = new JTextField();
        nb.setBounds(20, 40, 140, 25);
        add(nb);

        // Grupo / Años
        labelAños = new JLabel("Años:");
        labelAños.setBounds(20, 75, 100, 25);
        add(labelAños);

        yo = new JTextField();
        yo.setBounds(20, 100, 140, 25);
        add(yo);

        // Botones de acción
        registrar = new JButton("Registrar");
        registrar.setBounds(20, 145, 95, 25);
        registrar.addActionListener(e -> jButtonRegistrarActionPerformed(e));
        add(registrar);

        modificar = new JButton("Modificar");
        modificar.setBounds(130, 145, 95, 25);
        modificar.addActionListener(e -> jButtonModificarActionPerformed(e));
        add(modificar);

        eliminar = new JButton("Eliminar");
        eliminar.setBounds(240, 145, 95, 25);
        eliminar.addActionListener(e -> jButtonEliminarActionPerformed(e));
        add(eliminar);

        // Buscar alumno
        labelBuscarAlumno = new JLabel("Ingresa el código del alumno:");
        labelBuscarAlumno.setBounds(20, 195, 180, 25);
        add(labelBuscarAlumno);

        id_alumno = new JTextField();
        id_alumno.setBounds(200, 195, 135, 25);
        add(id_alumno);

        buscar = new JButton("Buscar");
        buscar.setBounds(20, 230, 80, 25);
        buscar.addActionListener(e -> jButtonBuscarActionPerformed(e));
        add(buscar);

        generarReporte = new JButton("Generar reporte");
        generarReporte.setBounds(200, 230, 135, 25);
        generarReporte.addActionListener(e -> jButtonGenerarReporteActionPerformed(e));
        add(generarReporte);

        // Label de estado / encontrado
        labelEncontrado = new JLabel("");
        labelEncontrado.setFont(new Font("Tahoma", Font.BOLD, 16));
        labelEncontrado.setBounds(20, 265, 300, 30);
        add(labelEncontrado);
    }

    private void jButtonRegistrarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Connection cn = DriverManager.getConnection("jdbc:mysql://localhost/bd_institucion", "root", "");
            PreparedStatement pst = cn.prepareStatement("insert into alumnos values(?,?,?)");
            pst.setString(1, "0");
            pst.setString(2, yo.getText().trim().toLowerCase());
            pst.setString(3, nb.getText().trim());
            pst.executeUpdate();

            nb.setText("");
            yo.setText("");
            labelEncontrado.setText("Registrado!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void jButtonBuscarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Connection cn = DriverManager.getConnection("jdbc:mysql://localhost/bd_institucion", "root", "");
            PreparedStatement pst = cn.prepareStatement("select * from alumnos where id_alumno = ?");
            pst.setString(1, id_alumno.getText().trim());

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                nb.setText(rs.getString("nombre"));
                yo.setText(rs.getString("años"));
                labelEncontrado.setText("");
            } else {
                JOptionPane.showMessageDialog(null, "Alumno no registrado");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void jButtonModificarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String id = id_alumno.getText().trim();
            Connection cn = DriverManager.getConnection("jdbc:mysql://localhost/bd_institucion", "root", "");
            PreparedStatement pst = cn.prepareStatement("update alumnos set nombre = ?, años = ? where id_alumno = ?");
            pst.setString(1, nb.getText().trim());
            pst.setString(2, yo.getText().trim());
            pst.setString(3, id);
            pst.executeUpdate();

            labelEncontrado.setText("Modificación exitosa!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void jButtonEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            Connection cn = DriverManager.getConnection("jdbc:mysql://localhost/bd_institucion", "root", "");
            PreparedStatement pst = cn.prepareStatement("delete from alumnos where id_alumno = ?");
            pst.setString(1, id_alumno.getText().trim());
            pst.executeUpdate();

            nb.setText("");
            yo.setText("");
            id_alumno.setText("");
            labelEncontrado.setText("Registro Eliminado!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void jButtonGenerarReporteActionPerformed(java.awt.event.ActionEvent evt) {
        Document documento = new Document();

        try {
            String rutaEscritorio = FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath();
            PdfWriter.getInstance(documento, new FileOutputStream(rutaEscritorio + "/ReporteAlumnos.pdf"));
            documento.open();

            PdfPTable tabla = new PdfPTable(3);
            tabla.addCell("ID_ALUMNO");
            tabla.addCell("Nombre");
            tabla.addCell("Años");

            try {
                Connection cn = DriverManager.getConnection("jdbc:mysql://localhost/bd_institucion", "root", "");
                PreparedStatement pst = cn.prepareStatement("select * from alumnos");
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    do {
                        tabla.addCell(rs.getString(1));
                        tabla.addCell(rs.getString(3));
                        tabla.addCell(rs.getString(2));
                    } while (rs.next());
                    documento.add(tabla);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            documento.close();
            JOptionPane.showMessageDialog(null, "Reporte Creado");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new RegistroAlumno().setVisible(true);
    }
}