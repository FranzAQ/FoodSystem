import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame implements ActionListener {

    // LISTA DOBLE
    ListaPedidos lista = new ListaPedidos();

    // PANEL
    JPanel panel;

    // TITULOS
    JLabel titulo, subtitulo;

    // BOTONES
    JButton btnRegistrar, btnMostrar,
            btnBuscar, btnEstado,
            btnEliminar, btnVentas,
            btnSalir;

    // FUENTES
    Font fuenteTitulo =
            new Font("Segoe UI", Font.BOLD, 30);

    Font fuenteBoton =
            new Font("Segoe UI", Font.BOLD, 15);

    Font fuenteSub =
            new Font("Segoe UI", Font.PLAIN, 14);

    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public Main() {

        // CONFIGURAR VENTANA
        setTitle("FoodSystem - Gestión de Pedidos");

        setSize(1000, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // PANEL PRINCIPAL
        panel = new JPanel() {

            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2d =
                        (Graphics2D) g;

                GradientPaint gp =
                        new GradientPaint(
                                0, 0,
                                new Color(20,10,35),

                                0, getHeight(),
                                new Color(50,20,80)
                        );

                g2d.setPaint(gp);

                g2d.fillRect(
                        0,
                        0,
                        getWidth(),
                        getHeight()
                );
            }
        };

        panel.setLayout(null);

        // TITULO
        titulo =
                new JLabel(
                        "FoodSystem - Gestión de Pedidos"
                );

        titulo.setBounds(
                240,
                35,
                600,
                45
        );

        titulo.setForeground(
                new Color(220,180,255)
        );

        titulo.setFont(fuenteTitulo);

        panel.add(titulo);

        // SUBTITULO
        subtitulo =
                new JLabel(
                        "Sistema moderno de administración de pedidos"
                );

        subtitulo.setBounds(
                285,
                80,
                420,
                25
        );

        subtitulo.setForeground(
                Color.LIGHT_GRAY
        );

        subtitulo.setFont(fuenteSub);

        panel.add(subtitulo);

        // PANEL CENTRAL
        JPanel card = new JPanel();

        card.setLayout(null);

        card.setBounds(
                300,
                150,
                400,
                420
        );

        card.setBackground(
                new Color(30,15,50)
        );

        card.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(170,120,255),
                                2
                        ),
                        new EmptyBorder(
                                10,
                                10,
                                10,
                                10
                        )
                )
        );

        panel.add(card);

        // BOTONES
        btnRegistrar =
                crearBoton(
                        "Registrar Pedido",
                        75,
                        35
                );

        btnMostrar =
                crearBoton(
                        "Mostrar Pedidos",
                        75,
                        90
                );

        btnBuscar =
                crearBoton(
                        "Buscar Pedido",
                        75,
                        145
                );

        btnEstado =
                crearBoton(
                        "Cambiar Estado",
                        75,
                        200
                );

        btnEliminar =
                crearBoton(
                        "Eliminar Pedido",
                        75,
                        255
                );

        btnVentas =
                crearBoton(
                        "Calcular Ventas",
                        75,
                        310
                );

        btnSalir =
                crearBoton(
                        "Salir",
                        75,
                        365
                );

        // AGREGAR BOTONES
        card.add(btnRegistrar);
        card.add(btnMostrar);
        card.add(btnBuscar);
        card.add(btnEstado);
        card.add(btnEliminar);
        card.add(btnVentas);
        card.add(btnSalir);

        // FOOTER
        JLabel footer =
                new JLabel(
                        "© 2026 FoodSystem Technologies"
                );

        footer.setBounds(
                390,
                620,
                300,
                20
        );

        footer.setForeground(
                new Color(190,190,190)
        );

        footer.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        12
                )
        );

        panel.add(footer);

        add(panel);

        setVisible(true);
    }

    // ==========================================
    // CREAR BOTONES
    // ==========================================

    public JButton crearBoton(
            String texto,
            int x,
            int y
    ) {

        JButton boton =
                new JButton(texto);

        boton.setBounds(
                x,
                y,
                250,
                40
        );

        boton.setBackground(
                new Color(90,40,140)
        );

        boton.setForeground(
                Color.WHITE
        );

        boton.setFocusPainted(false);

        boton.setFont(fuenteBoton);

        boton.setBorder(
                new LineBorder(
                        new Color(170,120,255),
                        1
                )
        );

        boton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        boton.addActionListener(this);

        return boton;
    }

    // ==========================================
    // EVENTOS
    // ==========================================

    @Override
    public void actionPerformed(ActionEvent e) {

        // REGISTRAR
        if (e.getSource() == btnRegistrar) {

            String cliente =
                    JOptionPane.showInputDialog(
                            "Cliente:"
                    );

            String pedido =
                    JOptionPane.showInputDialog(
                            "Pedido:"
                    );

            int mesa =
                    Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Mesa:"
                            )
                    );

            double total =
                    Double.parseDouble(
                            JOptionPane.showInputDialog(
                                    "Total bs:"
                            )
                    );

            lista.agregarPedido(
                    cliente,
                    pedido,
                    mesa,
                    total,
                    "Pendiente"
            );

            JOptionPane.showMessageDialog(
                    null,
                    "Pedido registrado correctamente"
            );
        }

        // MOSTRAR
        if (e.getSource() == btnMostrar) {

            JTextArea area =
                    new JTextArea(
                            lista.mostrarPedidos()
                    );

            area.setFont(
                    new Font(
                            "Consolas",
                            Font.PLAIN,
                            14
                    )
            );

            area.setBackground(
                    new Color(20,10,35)
            );

            area.setForeground(
                    new Color(230,230,255)
            );

            JScrollPane scroll =
                    new JScrollPane(area);

            scroll.setPreferredSize(
                    new Dimension(550,320)
            );

            JOptionPane.showMessageDialog(
                    null,
                    scroll,
                    "Lista de Pedidos",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // MOSTRAR EN OUTPUT
            System.out.println(
                    lista.mostrarPedidos()
            );
        }

        // BUSCAR
        if (e.getSource() == btnBuscar) {

            String buscar =
                    JOptionPane.showInputDialog(
                            "Cliente:"
                    );

            JOptionPane.showMessageDialog(
                    null,
                    lista.buscarPedido(buscar)
            );
        }

        // CAMBIAR ESTADO
        if (e.getSource() == btnEstado) {

            String cliente =
                    JOptionPane.showInputDialog(
                            "Cliente:"
                    );

            String estado =
                    JOptionPane.showInputDialog(
                            "Nuevo estado:"
                    );

            boolean actualizado =
                    lista.cambiarEstado(
                            cliente,
                            estado
                    );

            if (actualizado) {

                JOptionPane.showMessageDialog(
                        null,
                        "Estado actualizado"
                );

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Cliente no encontrado"
                );
            }
        }

        // ELIMINAR
        if (e.getSource() == btnEliminar) {

            String eliminar =
                    JOptionPane.showInputDialog(
                            "Cliente:"
                    );

            boolean eliminado =
                    lista.eliminarPedido(
                            eliminar
                    );

            if (eliminado) {

                JOptionPane.showMessageDialog(
                        null,
                        "Pedido eliminado"
                );

            } else {

                JOptionPane.showMessageDialog(
                        null,
                        "Pedido no encontrado"
                );
            }
        }

        // VENTAS
        if (e.getSource() == btnVentas) {

            JOptionPane.showMessageDialog(
                    null,
                    "TOTAL VENDIDO\n\n"
                  + lista.calcularVentas()
                  + " Bs"
            );
        }

        // SALIR
        if (e.getSource() == btnSalir) {

            int op =
                    JOptionPane.showConfirmDialog(
                            null,
                            "¿Desea salir del sistema?",
                            "Salir",
                            JOptionPane.YES_NO_OPTION
                    );

            if (op == 0) {

                System.exit(0);
            }
        }
    }

    // ==========================================
    // MAIN
    // ==========================================

    public static void main(String[] args) {

        new Main();
    }
}