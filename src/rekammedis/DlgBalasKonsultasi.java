/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * DlgRujuk.java
 *
 * Created on 31 Mei 10, 20:19:56
 */

package rekammedis;

import simrskhanza.*;
import kepegawaian.DlgCariDokter;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.Clock;
import java.util.Calendar;
import java.util.Date;
import javax.swing.Timer;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.html.HTMLEditorKit;
import laporan.DlgCariPenyakit;
import javax.swing.text.Document;
import javax.swing.text.html.StyleSheet;

/**
 *
 * @author perpustakaan
 */
public final class DlgBalasKonsultasi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private String diagnosa="",diagnosa2="",keluar="",status="",tgl="",sql="",nmpoli="";
    private PreparedStatement psobat,ps,ps2,ps3;
    private ResultSet rs,rs2,rs3;
    private int i=0,jmljawaban=0;
    private DlgCariPenyakit penyakit=new DlgCariPenyakit(null,false);
    private StringBuilder htmlContent;
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public DlgBalasKonsultasi(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocation(8,1);
        setSize(628,674);


        Object[] row={
            "No.Rujuk",
            "No.Rawat",
            "No.R.M.",
            "Nama Pasien",
            "Tgl Rujuk",
            "Jam Rujuk",
            "Anamnesa",
            "Pemeriksaan",
            "Diagnosa",
            "Terapi",
            "Kd Dokter",
            "Dokter Penerima",
            "Kd Dokter",
            "Dokter Pengirim",
            "Status"
        };
        tabMode=new DefaultTableModel(null,row){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 14; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(100);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(70);
            }else if(i==3){
                column.setPreferredWidth(200);
            }else if(i==4){
                column.setPreferredWidth(70);
            }else if(i==5){
                column.setPreferredWidth(70);
            }else if(i==6){
                column.setPreferredWidth(100);
            }else if(i==7){
                column.setPreferredWidth(100);
            }else if(i==8){
               column.setPreferredWidth(100);
            }else if(i==9){
                column.setPreferredWidth(100);
            }else if(i==10){
                column.setPreferredWidth(100);
            }else if(i==11){
                column.setPreferredWidth(200);
            }else if(i==12){
                column.setPreferredWidth(100);
            }else if(i==13){
                column.setPreferredWidth(200);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());

        KdDokPengirim.setDocument(new batasInput((byte)20).getKata(KdDokPengirim));
        jam();

        dokter2.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter2.getTable().getSelectedRow()!= -1){
                    KdDokPenerima.setText(dokter2.getTable().getValueAt(dokter2.getTable().getSelectedRow(),0).toString());
                    TDokterPenerima.setText(dokter2.getTable().getValueAt(dokter2.getTable().getSelectedRow(),1).toString());
                }   
                KdDokPenerima.requestFocus();
            }
            @Override
            public void windowIconified(WindowEvent e) {}
            @Override
            public void windowDeiconified(WindowEvent e) {}
            @Override
            public void windowActivated(WindowEvent e) {}
            @Override
            public void windowDeactivated(WindowEvent e) {}
        });
        
        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML.setEditable(true);
        LoadHTML.setEditorKit(kit);
        StyleSheet styleSheet = kit.getStyleSheet();
        styleSheet.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi5 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#AA0000;}"+
                ".isi6 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#FF0000;}"+
                ".isi7 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#C8C800;}"+
                ".isi8 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#00AA00;}"+
                ".isi9 td{font: 8.5px tahoma;border:none;height:12px;background: #ffffff;color:#969696;}"
        );
        
        Document doc = kit.createDefaultDocument();
        LoadHTML.setDocument(doc);
        
        ChkAccor.setSelected(false);
        isShow();
    }

    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private DlgCariDokter dokter2=new DlgCariDokter(null,false);

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        internalFrame1 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass9 = new widget.panelisi();
        R1 = new widget.RadioButton();
        R2 = new widget.RadioButton();
        Tgl1 = new widget.Tanggal();
        label18 = new widget.Label();
        Tgl2 = new widget.Tanggal();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnCari1 = new widget.Button();
        BtnKeluar = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        FormInput = new widget.PanelBiasa();
        NoRujukan = new widget.TextBox();
        jLabel8 = new widget.Label();
        jLabel4 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        DTPRujuk = new widget.Tanggal();
        TNoRM = new widget.TextBox();
        jLabel5 = new widget.Label();
        KdDokPengirim = new widget.TextBox();
        TDokterPengirim = new widget.TextBox();
        jLabel11 = new widget.Label();
        CmbJam = new widget.ComboBox();
        CmbMenit = new widget.ComboBox();
        ChkJln = new widget.CekBox();
        CmbDetik = new widget.ComboBox();
        jLabel10 = new widget.Label();
        KdDokPenerima = new widget.TextBox();
        TDokterPenerima = new widget.TextBox();
        btnDokter1 = new widget.Button();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        TabData = new javax.swing.JTabbedPane();
        FormPhoto = new widget.PanelBiasa();
        Scroll4 = new widget.ScrollPane();
        LoadHTML = new widget.editorpane();
        FormHasilRadiologi = new widget.PanelBiasa();
        FormInput1 = new widget.PanelBiasa();
        jLabel16 = new widget.Label();
        scrollPane4 = new widget.ScrollPane();
        Pemeriksaan = new widget.TextArea();
        jLabel17 = new widget.Label();
        scrollPane5 = new widget.ScrollPane();
        Diagnosa = new widget.TextArea();
        jLabel18 = new widget.Label();
        scrollPane6 = new widget.ScrollPane();
        Terapi = new widget.TextArea();
        BtnCari2 = new widget.Button();
        BtnCari4 = new widget.Button();
        panelGlass6 = new widget.panelisi();
        BtnSimpan1 = new widget.Button();
        BtnPrint1 = new widget.Button();
        BtnBatal = new widget.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Balas Surat Rujukan / Konsutasi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setAutoCreateRowSorter(true);
        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbObatKeyReleased(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame1.add(Scroll, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 50));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        R1.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.pink));
        buttonGroup1.add(R1);
        R1.setSelected(true);
        R1.setText("Menunggu Jawaban Konsultasi");
        R1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        R1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        R1.setName("R1"); // NOI18N
        R1.setPreferredSize(new java.awt.Dimension(210, 23));
        R1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                R1ActionPerformed(evt);
            }
        });
        panelGlass9.add(R1);

        R2.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.pink));
        buttonGroup1.add(R2);
        R2.setText("Konsultasi Sudah Dijawab :");
        R2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        R2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        R2.setName("R2"); // NOI18N
        R2.setPreferredSize(new java.awt.Dimension(150, 23));
        panelGlass9.add(R2);

        Tgl1.setDisplayFormat("dd-MM-yyyy");
        Tgl1.setName("Tgl1"); // NOI18N
        Tgl1.setPreferredSize(new java.awt.Dimension(90, 23));
        Tgl1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tgl1KeyPressed(evt);
            }
        });
        panelGlass9.add(Tgl1);

        label18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        label18.setText("s.d.");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(25, 23));
        panelGlass9.add(label18);

        Tgl2.setDisplayFormat("dd-MM-yyyy");
        Tgl2.setName("Tgl2"); // NOI18N
        Tgl2.setPreferredSize(new java.awt.Dimension(90, 23));
        Tgl2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tgl2KeyPressed(evt);
            }
        });
        panelGlass9.add(Tgl2);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(65, 23));
        panelGlass9.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 23));
        panelGlass9.add(LCount);

        BtnCari1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari1.setMnemonic('2');
        BtnCari1.setToolTipText("Alt+2");
        BtnCari1.setName("BtnCari1"); // NOI18N
        BtnCari1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCari1ActionPerformed(evt);
            }
        });
        panelGlass9.add(BtnCari1);

        BtnKeluar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar.setMnemonic('K');
        BtnKeluar.setText("Keluar");
        BtnKeluar.setToolTipText("Alt+K");
        BtnKeluar.setName("BtnKeluar"); // NOI18N
        BtnKeluar.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluarActionPerformed(evt);
            }
        });
        BtnKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKeluarKeyPressed(evt);
            }
        });
        panelGlass9.add(BtnKeluar);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 110));
        FormInput.setLayout(null);

        NoRujukan.setEditable(false);
        NoRujukan.setHighlighter(null);
        NoRujukan.setName("NoRujukan"); // NOI18N
        NoRujukan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoRujukanKeyPressed(evt);
            }
        });
        FormInput.add(NoRujukan);
        NoRujukan.setBounds(460, 40, 220, 23);

        jLabel8.setText("Tanggal :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(0, 40, 60, 23);

        jLabel4.setText("No.Rawat :");
        jLabel4.setName("jLabel4"); // NOI18N
        FormInput.add(jLabel4);
        jLabel4.setBounds(0, 10, 72, 23);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(75, 10, 141, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        TPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasienKeyPressed(evt);
            }
        });
        FormInput.add(TPasien);
        TPasien.setBounds(340, 10, 340, 23);

        DTPRujuk.setForeground(new java.awt.Color(50, 70, 50));
        DTPRujuk.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "12-07-2024" }));
        DTPRujuk.setDisplayFormat("dd-MM-yyyy");
        DTPRujuk.setName("DTPRujuk"); // NOI18N
        DTPRujuk.setOpaque(false);
        DTPRujuk.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DTPRujukKeyPressed(evt);
            }
        });
        FormInput.add(DTPRujuk);
        DTPRujuk.setBounds(70, 40, 100, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        TNoRM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRMKeyPressed(evt);
            }
        });
        FormInput.add(TNoRM);
        TNoRM.setBounds(218, 10, 120, 23);

        jLabel5.setText("Dokter Pengirim :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(0, 70, 100, 23);

        KdDokPengirim.setEditable(false);
        KdDokPengirim.setHighlighter(null);
        KdDokPengirim.setName("KdDokPengirim"); // NOI18N
        KdDokPengirim.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdDokPengirimKeyPressed(evt);
            }
        });
        FormInput.add(KdDokPengirim);
        KdDokPengirim.setBounds(110, 70, 100, 23);

        TDokterPengirim.setEditable(false);
        TDokterPengirim.setHighlighter(null);
        TDokterPengirim.setName("TDokterPengirim"); // NOI18N
        TDokterPengirim.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TDokterPengirimKeyPressed(evt);
            }
        });
        FormInput.add(TDokterPengirim);
        TDokterPengirim.setBounds(220, 70, 180, 23);

        jLabel11.setText("Jam :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(180, 40, 40, 23);

        CmbJam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23" }));
        CmbJam.setName("CmbJam"); // NOI18N
        CmbJam.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbJamKeyPressed(evt);
            }
        });
        FormInput.add(CmbJam);
        CmbJam.setBounds(230, 40, 62, 23);

        CmbMenit.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        CmbMenit.setName("CmbMenit"); // NOI18N
        CmbMenit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbMenitKeyPressed(evt);
            }
        });
        FormInput.add(CmbMenit);
        CmbMenit.setBounds(290, 40, 62, 23);

        ChkJln.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(195, 215, 195)));
        ChkJln.setSelected(true);
        ChkJln.setBorderPainted(true);
        ChkJln.setBorderPaintedFlat(true);
        ChkJln.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ChkJln.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkJln.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkJln.setName("ChkJln"); // NOI18N
        FormInput.add(ChkJln);
        ChkJln.setBounds(420, 40, 23, 23);

        CmbDetik.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "00", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32", "33", "34", "35", "36", "37", "38", "39", "40", "41", "42", "43", "44", "45", "46", "47", "48", "49", "50", "51", "52", "53", "54", "55", "56", "57", "58", "59" }));
        CmbDetik.setName("CmbDetik"); // NOI18N
        CmbDetik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                CmbDetikKeyPressed(evt);
            }
        });
        FormInput.add(CmbDetik);
        CmbDetik.setBounds(360, 40, 62, 23);

        jLabel10.setText("Dokter Penerima :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(440, 70, 100, 23);

        KdDokPenerima.setEditable(false);
        KdDokPenerima.setHighlighter(null);
        KdDokPenerima.setName("KdDokPenerima"); // NOI18N
        KdDokPenerima.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdDokPenerimaKeyPressed(evt);
            }
        });
        FormInput.add(KdDokPenerima);
        KdDokPenerima.setBounds(550, 70, 100, 23);

        TDokterPenerima.setEditable(false);
        TDokterPenerima.setHighlighter(null);
        TDokterPenerima.setName("TDokterPenerima"); // NOI18N
        TDokterPenerima.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TDokterPenerimaKeyPressed(evt);
            }
        });
        FormInput.add(TDokterPenerima);
        TDokterPenerima.setBounds(660, 70, 180, 23);

        btnDokter1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnDokter1.setMnemonic('2');
        btnDokter1.setToolTipText("Alt+2");
        btnDokter1.setName("btnDokter1"); // NOI18N
        btnDokter1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDokter1ActionPerformed(evt);
            }
        });
        FormInput.add(btnDokter1);
        btnDokter1.setBounds(840, 70, 28, 23);

        PanelInput.add(FormInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        PanelAccor.setBackground(new java.awt.Color(255, 255, 255));
        PanelAccor.setName("PanelAccor"); // NOI18N
        PanelAccor.setPreferredSize(new java.awt.Dimension(445, 43));
        PanelAccor.setLayout(new java.awt.BorderLayout(1, 1));

        ChkAccor.setBackground(new java.awt.Color(204, 255, 255));
        ChkAccor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setSelected(true);
        ChkAccor.setText("Detail");
        ChkAccor.setFocusable(false);
        ChkAccor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ChkAccor.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ChkAccor.setName("ChkAccor"); // NOI18N
        ChkAccor.setPreferredSize(new java.awt.Dimension(15, 20));
        ChkAccor.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kiri.png"))); // NOI18N
        ChkAccor.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/kanan.png"))); // NOI18N
        ChkAccor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkAccorActionPerformed(evt);
            }
        });
        PanelAccor.add(ChkAccor, java.awt.BorderLayout.WEST);

        TabData.setBackground(new java.awt.Color(254, 255, 254));
        TabData.setForeground(new java.awt.Color(50, 50, 50));
        TabData.setName("TabData"); // NOI18N
        TabData.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabDataMouseClicked(evt);
            }
        });

        FormPhoto.setBackground(new java.awt.Color(255, 255, 255));
        FormPhoto.setBorder(null);
        FormPhoto.setName("FormPhoto"); // NOI18N
        FormPhoto.setPreferredSize(new java.awt.Dimension(400, 700));
        FormPhoto.setLayout(new java.awt.BorderLayout());

        Scroll4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll4.setName("Scroll4"); // NOI18N
        Scroll4.setOpaque(true);
        Scroll4.setPreferredSize(new java.awt.Dimension(400, 400));

        LoadHTML.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        LoadHTML.setName("LoadHTML"); // NOI18N
        Scroll4.setViewportView(LoadHTML);

        FormPhoto.add(Scroll4, java.awt.BorderLayout.CENTER);

        TabData.addTab("Detail Konsultasi", FormPhoto);

        FormHasilRadiologi.setBackground(new java.awt.Color(255, 255, 255));
        FormHasilRadiologi.setBorder(null);
        FormHasilRadiologi.setName("FormHasilRadiologi"); // NOI18N
        FormHasilRadiologi.setPreferredSize(new java.awt.Dimension(115, 73));
        FormHasilRadiologi.setLayout(new java.awt.BorderLayout(1, 1));

        FormInput1.setName("FormInput1"); // NOI18N
        FormInput1.setPreferredSize(new java.awt.Dimension(100, 320));
        FormInput1.setLayout(null);

        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel16.setText("Pemeriksaan (Fisik, Lab,Radiologi, dsb) :");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput1.add(jLabel16);
        jLabel16.setBounds(10, 130, 230, 20);

        scrollPane4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane4.setName("scrollPane4"); // NOI18N

        Pemeriksaan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Pemeriksaan.setColumns(20);
        Pemeriksaan.setRows(5);
        Pemeriksaan.setName("Pemeriksaan"); // NOI18N
        Pemeriksaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PemeriksaanKeyPressed(evt);
            }
        });
        scrollPane4.setViewportView(Pemeriksaan);

        FormInput1.add(scrollPane4);
        scrollPane4.setBounds(10, 160, 330, 70);

        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel17.setText("Diagnosa :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput1.add(jLabel17);
        jLabel17.setBounds(10, 20, 90, 14);

        scrollPane5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane5.setName("scrollPane5"); // NOI18N

        Diagnosa.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Diagnosa.setColumns(20);
        Diagnosa.setRows(5);
        Diagnosa.setName("Diagnosa"); // NOI18N
        Diagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaKeyPressed(evt);
            }
        });
        scrollPane5.setViewportView(Diagnosa);

        FormInput1.add(scrollPane5);
        scrollPane5.setBounds(10, 40, 330, 70);

        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel18.setText("Terapi yang terlah diberikan :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput1.add(jLabel18);
        jLabel18.setBounds(390, 20, 280, 14);

        scrollPane6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane6.setName("scrollPane6"); // NOI18N

        Terapi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Terapi.setColumns(20);
        Terapi.setRows(5);
        Terapi.setName("Terapi"); // NOI18N
        Terapi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TerapiKeyPressed(evt);
            }
        });
        scrollPane6.setViewportView(Terapi);

        FormInput1.add(scrollPane6);
        scrollPane6.setBounds(390, 40, 330, 190);

        BtnCari2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/add-file-16x16.png"))); // NOI18N
        BtnCari2.setMnemonic('3');
        BtnCari2.setToolTipText("Alt+3");
        BtnCari2.setName("BtnCari2"); // NOI18N
        BtnCari2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCari2ActionPerformed(evt);
            }
        });
        BtnCari2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCari2KeyPressed(evt);
            }
        });
        FormInput1.add(BtnCari2);
        BtnCari2.setBounds(340, 60, 30, 30);

        BtnCari4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/add-file-16x16.png"))); // NOI18N
        BtnCari4.setMnemonic('3');
        BtnCari4.setToolTipText("Alt+3");
        BtnCari4.setName("BtnCari4"); // NOI18N
        BtnCari4.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCari4ActionPerformed(evt);
            }
        });
        BtnCari4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCari4KeyPressed(evt);
            }
        });
        FormInput1.add(BtnCari4);
        BtnCari4.setBounds(340, 180, 30, 23);

        FormHasilRadiologi.add(FormInput1, java.awt.BorderLayout.CENTER);

        panelGlass6.setBorder(null);
        panelGlass6.setName("panelGlass6"); // NOI18N
        panelGlass6.setPreferredSize(new java.awt.Dimension(115, 40));

        BtnSimpan1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan1.setMnemonic('U');
        BtnSimpan1.setText("Update");
        BtnSimpan1.setToolTipText("Alt+U");
        BtnSimpan1.setName("BtnSimpan1"); // NOI18N
        BtnSimpan1.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpan1ActionPerformed(evt);
            }
        });
        BtnSimpan1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpan1KeyPressed(evt);
            }
        });
        panelGlass6.add(BtnSimpan1);

        BtnPrint1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint1.setMnemonic('T');
        BtnPrint1.setText("Cetak");
        BtnPrint1.setToolTipText("Alt+T");
        BtnPrint1.setName("BtnPrint1"); // NOI18N
        BtnPrint1.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPrint1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrint1ActionPerformed(evt);
            }
        });
        BtnPrint1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPrint1KeyPressed(evt);
            }
        });
        panelGlass6.add(BtnPrint1);

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/delete_folder.png"))); // NOI18N
        BtnBatal.setMnemonic('U');
        BtnBatal.setText("Hapus  Jawaban");
        BtnBatal.setToolTipText("Alt+U");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(170, 30));
        BtnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBatalActionPerformed(evt);
            }
        });
        BtnBatal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnBatalKeyPressed(evt);
            }
        });
        panelGlass6.add(BtnBatal);

        FormHasilRadiologi.add(panelGlass6, java.awt.BorderLayout.PAGE_END);

        TabData.addTab("Balas Konsultasi", FormHasilRadiologi);

        PanelAccor.add(TabData, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelAccor, java.awt.BorderLayout.EAST);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                ChkAccor.setSelected(true);
                isShow();
                getData();
            } catch (java.lang.NullPointerException e) {
            }
        }
}//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyReleased
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    ChkAccor.setSelected(true);
                    isShow();
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
    }//GEN-LAST:event_tbObatKeyReleased

    private void CmbDetikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbDetikKeyPressed
       
    }//GEN-LAST:event_CmbDetikKeyPressed

    private void CmbMenitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbMenitKeyPressed
        Valid.pindah(evt,CmbJam,CmbDetik);
    }//GEN-LAST:event_CmbMenitKeyPressed

    private void CmbJamKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_CmbJamKeyPressed
        Valid.pindah(evt,DTPRujuk,CmbMenit);
    }//GEN-LAST:event_CmbJamKeyPressed

    private void TDokterPengirimKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TDokterPengirimKeyPressed
        //Valid.pindah(evt,TKd,TSpek);
    }//GEN-LAST:event_TDokterPengirimKeyPressed

    private void KdDokPengirimKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdDokPengirimKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            TDokterPengirim.setText(dokter.tampil3(KdDokPengirim.getText()));
        }
    }//GEN-LAST:event_KdDokPengirimKeyPressed

    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRMKeyPressed
        // Valid.pindah(evt, TNm, BtnSimpan);
    }//GEN-LAST:event_TNoRMKeyPressed

    private void DTPRujukKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DTPRujukKeyPressed
      
    }//GEN-LAST:event_DTPRujukKeyPressed

    private void TPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasienKeyPressed

    }//GEN-LAST:event_TPasienKeyPressed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
            isPsien();
        }else{
           
        }
    }//GEN-LAST:event_TNoRwKeyPressed

    private void KdDokPenerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdDokPenerimaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KdDokPenerimaKeyPressed

    private void TDokterPenerimaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TDokterPenerimaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TDokterPenerimaKeyPressed

    private void btnDokter1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDokter1ActionPerformed
        dokter2.isCek();
        dokter2.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter2.setLocationRelativeTo(internalFrame1);
        dokter2.setVisible(true);
    }//GEN-LAST:event_btnDokter1ActionPerformed

    private void NoRujukanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoRujukanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NoRujukanKeyPressed

    private void ChkAccorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkAccorActionPerformed
        if(tbObat.getSelectedRow()!= -1){
            isShow();
        }else{
            ChkAccor.setSelected(false);
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data yang mau ditampilkan...!!!!");
        }
    }//GEN-LAST:event_ChkAccorActionPerformed

    private void simpanjawaban(){
        if(Sequel.menyimpantf2("jawaban_rujukan_internal_customrsms","?,?,?,?,?,?,?,?,?","Hasil Pemeriksaan", 9,new String[]{
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),
                TNoRw.getText(),
                Valid.SetTgl(DTPRujuk.getSelectedItem()+""),
                CmbJam.getSelectedItem()+":"+CmbMenit.getSelectedItem()+":"+CmbDetik.getSelectedItem(),
                Diagnosa.getText(),
                Pemeriksaan.getText(),
                Terapi.getText(),
                KdDokPenerima.getText(),
                KdDokPengirim.getText()
            })==true){
                Sequel.mengedit("rujukan_internal_customrsms","nomor=?","status=?",2,new String[]{"Selesai",NoRujukan.getText()});
                R2.setSelected(true);
                tampil();
                ChkAccor.setSelected(false);
                isShow();
                
            }else{
                Sequel.queryu2("update jawaban_rujukan_internal_customrsms set tgl_jawab=?,jam_jawab=?,diagnosa=?,pemeriksaan=?,terapi=?,dokter_penerima=?,dokter_pengirim=? where nomor=?",8,new String[]{
                    Valid.SetTgl(DTPRujuk.getSelectedItem()+""),
                    CmbJam.getSelectedItem()+":"+CmbMenit.getSelectedItem()+":"+CmbDetik.getSelectedItem(),
                    Diagnosa.getText(),
                    Pemeriksaan.getText(),
                    Terapi.getText(),
                    KdDokPenerima.getText(),
                    KdDokPengirim.getText(),
                    tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
                });
                Sequel.mengedit("rujukan_internal_customrsms","nomor=?","status=?",2,new String[]{"Selesai",NoRujukan.getText()});
                R2.setSelected(true);
                tampil();
                ChkAccor.setSelected(false);
                isShow();
            }
                
            JOptionPane.showMessageDialog(null,"Proses update selesai...!!!!"); 
    }
    private void BtnSimpan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpan1ActionPerformed
        if(NoRujukan.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, silahkan pilih data terlebih dahulu...!!!!"); 
        }else if((KdDokPengirim.getText().equals(KdDokPenerima.getText()))){
             JOptionPane.showMessageDialog(null,"Maaf, Dokter yang dikonsuli jangan diri sendiri...!");
        }else if(Diagnosa.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Diagnosa Belum Diisi"); 
        }else if(Pemeriksaan.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pemeriksaan Belum Diisi"); 
        }else if(Terapi.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Terapi Belum Diisi"); 
        }else{
            if(koneksiDB.DOKTERKONSUL().equals("aktif")){
                if(akses.getkode().equals("Admin Utama")){
                    simpanjawaban();
                }else{
                    if(KdDokPengirim.getText().equals(akses.getkode())){
                        simpanjawaban();
                    }else{
                        JOptionPane.showMessageDialog(null,"Maaf, User Login Bukan Dokter Pengirim");
                    }
                }

            }else{
                simpanjawaban();
            }
        }
    }//GEN-LAST:event_BtnSimpan1ActionPerformed

    private void BtnSimpan1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpan1KeyPressed
        
    }//GEN-LAST:event_BtnSimpan1KeyPressed

    private void BtnPrint1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrint1ActionPerformed
        jmljawaban=Sequel.cariInteger("select count(jawaban_rujukan_internal_customrsms.nomor) from jawaban_rujukan_internal_customrsms where jawaban_rujukan_internal_customrsms.nomor=?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
        if(TPasien.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu pasien...!!!");
        }else if(jmljawaban <= 0){
            JOptionPane.showMessageDialog(null,"Maaf, Belum ada jawaban...!!!");
        }else{
            this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            Map<String, Object> param = new HashMap<>();
            param.put("nomor",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());  
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            param.put("logo2",Sequel.cariGambar("select setting.logo from setting"));
            param.put("finger","Dikeluarkan di "+akses.getnamars()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),12).toString()+"\nID "+tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            param.put("finger2","Dikeluarkan di "+akses.getnamars()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),10).toString()+"\nID "+tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            Valid.MyReport("rptJawabanSuratRujukanKonusltasi.jasper","report","::[ Surat Rujukan / Konsultasi ]::",param);
            this.setCursor(Cursor.getDefaultCursor());  
        }
    }//GEN-LAST:event_BtnPrint1ActionPerformed

    private void BtnPrint1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrint1KeyPressed
        
    }//GEN-LAST:event_BtnPrint1KeyPressed

    private void TabDataMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabDataMouseClicked
        
    }//GEN-LAST:event_TabDataMouseClicked

    private void Tgl1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tgl1KeyPressed
        Valid.pindah(evt, BtnKeluar, Tgl2);
    }//GEN-LAST:event_Tgl1KeyPressed

    private void Tgl2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tgl2KeyPressed
       
    }//GEN-LAST:event_Tgl2KeyPressed

    private void R1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_R1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_R1ActionPerformed

    private void BtnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari1ActionPerformed
        tampil();
    }//GEN-LAST:event_BtnCari1ActionPerformed

    private void PemeriksaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PemeriksaanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_PemeriksaanKeyPressed

    private void DiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DiagnosaKeyPressed

    private void TerapiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TerapiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TerapiKeyPressed

    private void BtnCari2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari2ActionPerformed
        Diagnosa.setText(Sequel.cariIsi("select pemeriksaan_ralan.penilaian from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat='"+TNoRw.getText()+"'"));
    }//GEN-LAST:event_BtnCari2ActionPerformed

    private void BtnCari2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnCari2KeyPressed

    private void BtnCari4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCari4ActionPerformed
        Pemeriksaan.setText(Sequel.cariIsi("select pemeriksaan_ralan.pemeriksaan from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat='"+TNoRw.getText()+"'"));
    }//GEN-LAST:event_BtnCari4ActionPerformed

    private void BtnCari4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCari4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnCari4KeyPressed

    private void bataljawab(){
       try {
            i=JOptionPane.showConfirmDialog(null, "Batal Jawab Konsultasi????","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if(i==JOptionPane.YES_OPTION){
                Sequel.queryu2("delete from jawaban_rujukan_internal_customrsms where nomor=?",1,new String[]{
                      tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
                });
                Diagnosa.setText("");
                Pemeriksaan.setText("");
                Terapi.setText("");
                Sequel.mengedit("rujukan_internal_customrsms","nomor=?","status=?",2,new String[]{"Menunggu",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()});
                R1.setSelected(true);
                tampil();
                ChkAccor.setSelected(false);
                isShow();
               
            }
        } catch (Exception e) {
        }  
    }
    
    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        if(koneksiDB.DOKTERKONSUL().equals("aktif")){
            if(akses.getkode().equals("Admin Utama")){
                bataljawab();
            }else{
                if(KdDokPengirim.getText().equals(akses.getkode())){
                    bataljawab();
                }else{
                    JOptionPane.showMessageDialog(null,"Maaf, User Login Bukan Dokter Pengirim");
                }
            }
        }else{
            bataljawab();
        }
    }//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnBatalKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgBalasKonsultasi dialog = new DlgBalasKonsultasi(new javax.swing.JFrame(), true);
            dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {
                    System.exit(0);
                }
            });
            dialog.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private widget.Button BtnBatal;
    private widget.Button BtnCari1;
    private widget.Button BtnCari2;
    private widget.Button BtnCari4;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint1;
    private widget.Button BtnSimpan1;
    private widget.CekBox ChkAccor;
    private widget.CekBox ChkJln;
    private widget.ComboBox CmbDetik;
    private widget.ComboBox CmbJam;
    private widget.ComboBox CmbMenit;
    private widget.Tanggal DTPRujuk;
    private widget.TextArea Diagnosa;
    private widget.PanelBiasa FormHasilRadiologi;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormInput1;
    private widget.PanelBiasa FormPhoto;
    private widget.TextBox KdDokPenerima;
    private widget.TextBox KdDokPengirim;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.TextBox NoRujukan;
    private widget.PanelBiasa PanelAccor;
    private javax.swing.JPanel PanelInput;
    private widget.TextArea Pemeriksaan;
    private widget.RadioButton R1;
    private widget.RadioButton R2;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll4;
    private widget.TextBox TDokterPenerima;
    private widget.TextBox TDokterPengirim;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private javax.swing.JTabbedPane TabData;
    private widget.TextArea Terapi;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.Button btnDokter1;
    private javax.swing.ButtonGroup buttonGroup1;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private javax.swing.JPanel jPanel3;
    private widget.Label label18;
    private widget.panelisi panelGlass6;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollPane4;
    private widget.ScrollPane scrollPane5;
    private widget.ScrollPane scrollPane6;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{  
       
            if(R1.isSelected()==true){
                ps=koneksi.prepareStatement(
                    " select rujukan_internal_customrsms.nomor,rujukan_internal_customrsms.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,rujukan_internal_customrsms.tgl_rujuk,rujukan_internal_customrsms.jam_rujuk," +
                    "rujukan_internal_customrsms.anamnesa,rujukan_internal_customrsms.pemeriksaan," +
                    "rujukan_internal_customrsms.diagnosa,rujukan_internal_customrsms.terapi," +
                    "rujukan_internal_customrsms.dokter_penerima,dr_penerima.nm_dokter as nm_dokter_penerima," +
                    "rujukan_internal_customrsms.dokter_pengirim, dr_pengirim.nm_dokter as nm_dokter_pegirim,rujukan_internal_customrsms.status " +
                    "from rujukan_internal_customrsms  " +
                    "inner join reg_periksa " +
                    "inner join pasien " +
                    "inner join dokter as dr_penerima " +
                    "inner join dokter as dr_pengirim on rujukan_internal_customrsms.no_rawat=reg_periksa.no_rawat " +
                    "and reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                    "and rujukan_internal_customrsms.dokter_penerima=dr_penerima.kd_dokter " +
                    "and rujukan_internal_customrsms.dokter_pengirim=dr_pengirim.kd_dokter " +
                    "where reg_periksa.no_rkm_medis=? and rujukan_internal_customrsms.dokter_penerima=? and rujukan_internal_customrsms.nomor not in (select DISTINCT jawaban_rujukan_internal_customrsms.nomor from jawaban_rujukan_internal_customrsms) order by rujukan_internal_customrsms.tgl_rujuk DESC,rujukan_internal_customrsms.jam_rujuk DESC");
            }else if(R2.isSelected()==true){
              ps=koneksi.prepareStatement(
                    "select rujukan_internal_customrsms.nomor,rujukan_internal_customrsms.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,rujukan_internal_customrsms.tgl_rujuk,rujukan_internal_customrsms.jam_rujuk," +
                    "rujukan_internal_customrsms.anamnesa,rujukan_internal_customrsms.pemeriksaan," +
                    "rujukan_internal_customrsms.diagnosa,rujukan_internal_customrsms.terapi," +
                    "rujukan_internal_customrsms.dokter_penerima,dr_penerima.nm_dokter as nm_dokter_penerima," +
                    "rujukan_internal_customrsms.dokter_pengirim, dr_pengirim.nm_dokter as nm_dokter_pegirim,rujukan_internal_customrsms.status " +
                    "from rujukan_internal_customrsms " +
                    "inner join reg_periksa " +
                    "inner join pasien  " +
                    "inner join dokter as dr_penerima " +
                    "inner join dokter as dr_pengirim on rujukan_internal_customrsms.no_rawat=reg_periksa.no_rawat " +
                    "inner join jawaban_rujukan_internal_customrsms on rujukan_internal_customrsms.nomor=jawaban_rujukan_internal_customrsms.nomor " +
                    "and reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                    "and rujukan_internal_customrsms.dokter_penerima=dr_penerima.kd_dokter " +
                    "and rujukan_internal_customrsms.dokter_pengirim=dr_pengirim.kd_dokter " +
                    "where reg_periksa.no_rkm_medis=? and rujukan_internal_customrsms.dokter_penerima=? and jawaban_rujukan_internal_customrsms.tgl_jawab between ? and ? order by rujukan_internal_customrsms.tgl_rujuk DESC,rujukan_internal_customrsms.jam_rujuk DESC");
            }
            
            try {
                i=0;
                if(R1.isSelected()==true){
                    ps.setString(1,TNoRM.getText().trim());
                    ps.setString(2,KdDokPengirim.getText().trim());
                }else if(R2.isSelected()==true){
                    ps.setString(1,TNoRM.getText().trim());
                    ps.setString(2,KdDokPengirim.getText().trim());
                    ps.setString(3,Valid.SetTgl(Tgl1.getSelectedItem()+""));
                    ps.setString(4,Valid.SetTgl(Tgl2.getSelectedItem()+""));
                }
                
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4),
                        rs.getString(5),
                        rs.getString(6),
                        rs.getString(7),
                        rs.getString(8),
                        rs.getString(9),
                        rs.getString(10),
                        rs.getString(11),
                        rs.getString(12),
                        rs.getString(13),
                        rs.getString(14),
                        rs.getString(15)
                    });
                }
            } catch (Exception e) {
                System.out.println("Notifikasi 1 : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }                
        }catch(Exception e){
            System.out.println("Notifikasi 2: "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    public void emptTeks() {
        DTPRujuk.setDate(new Date());
//        Valid.autoNomer3("select ifnull(MAX(CONVERT(RIGHT(rujukan_internal_customrsms.nomor,3),signed)),0) from rujukan_internal_customrsms where rujukan_internal_customrsms.tgl_rujuk='"+Valid.SetTgl(DTPRujuk.getSelectedItem()+"")+"' ",
//                "RJ"+DTPRujuk.getSelectedItem().toString().substring(6,10)+DTPRujuk.getSelectedItem().toString().substring(3,5)+DTPRujuk.getSelectedItem().toString().substring(0,2),3,NoRujukan);
        NoRujukan.requestFocus();
    }

//    public void load(String param) {
//        if(! param.equals("")){
//            KdDokPengirim.setText(param);   
//            KdDokPengirim.setEditable(false);
//            btnDokter.setEnabled(false);
//            TDokterPengirim.setText(dokter.tampil3(param));
//        }else if(param.equals("")){
//            KdDokPengirim.setText("");   
//            KdDokPengirim.setEditable(true);
//            btnDokter.setEnabled(true);
//        }
//    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            NoRujukan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            //TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            KdDokPengirim.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            TDokterPengirim.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            KdDokPenerima.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            TDokterPenerima.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString()); 
            try {
                ps=koneksi.prepareStatement(
                        "select rujukan_internal_customrsms.nomor,rujukan_internal_customrsms.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,rujukan_internal_customrsms.tgl_rujuk,rujukan_internal_customrsms.jam_rujuk," +
                        "rujukan_internal_customrsms.anamnesa,rujukan_internal_customrsms.pemeriksaan," +
                        "rujukan_internal_customrsms.diagnosa,rujukan_internal_customrsms.terapi," +
                        "rujukan_internal_customrsms.dokter_penerima,dr_penerima.nm_dokter as nm_dokter_penerima," +
                        "rujukan_internal_customrsms.dokter_pengirim, dr_pengirim.nm_dokter as nm_dokter_pegirim " +
                        "from rujukan_internal_customrsms " +
                        "inner join reg_periksa  " +
                        "inner join pasien  " +
                        "inner join dokter as dr_penerima " +
                        "inner join dokter as dr_pengirim " +
                        "on rujukan_internal_customrsms.no_rawat=reg_periksa.no_rawat " +
                        "and reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                        "and rujukan_internal_customrsms.dokter_penerima=dr_penerima.kd_dokter " +
                        "and rujukan_internal_customrsms.dokter_pengirim=dr_pengirim.kd_dokter " +
                        "where rujukan_internal_customrsms.nomor=?");
                
                 ps2=koneksi.prepareStatement(
                        "select poliklinik.nm_poli,reg_periksa.kd_poli,reg_periksa.no_rawat from reg_periksa " +
                        "INNER JOIN poliklinik " +
                        "on reg_periksa.kd_poli=poliklinik.kd_poli " +
                        "where reg_periksa.no_rawat=?");
                 
                 ps3=koneksi.prepareStatement(
                        "select jawaban_rujukan_internal_customrsms.diagnosa," +
                        "jawaban_rujukan_internal_customrsms.pemeriksaan,jawaban_rujukan_internal_customrsms.terapi," +
                        "jawaban_rujukan_internal_customrsms.tgl_jawab,jawaban_rujukan_internal_customrsms.jam_jawab " +
                        "from jawaban_rujukan_internal_customrsms WHERE jawaban_rujukan_internal_customrsms.nomor=?");
                 try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    ps2.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
                    ps3.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    
                    rs2=ps2.executeQuery();
                    nmpoli="";
                    if(rs2.next()){
                          nmpoli=rs2.getString("nm_poli");
                    }
                    
                    rs3=ps3.executeQuery();
                    if(rs3.next()){
                        Diagnosa.setText(rs3.getString("diagnosa"));
                        Pemeriksaan.setText(rs3.getString("pemeriksaan"));
                        Terapi.setText(rs3.getString("terapi"));
                        Valid.SetTgl(DTPRujuk,rs3.getString("tgl_jawab"));
//                        CmbJam.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(0,2));
//                        CmbMenit.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(3,5));
//                        CmbDetik.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString().substring(6,8));
                    }else{
                        Diagnosa.setText("");
                        Pemeriksaan.setText("");
                        Terapi.setText("");
                        DTPRujuk.setDate(new Date());
                    }
                   
                    if(rs.next()){
                        htmlContent = new StringBuilder();
                        htmlContent.append(
                            "<tr class='isi'>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Tgl Rujuk</td>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                "<td valign='middle' align='left' width='80%'>"+rs.getString("tgl_rujuk")+"</td>"+
                            "</tr>"+
                            "<tr class='isi'>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Dokter Pengirim</td>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                "<td valign='middle' align='left' width='80%'>"+rs.getString("nm_dokter_pegirim")+"    ( "+nmpoli+" )"+"</td>"+
                            "</tr>"+
                            "<tr class='isi'>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Dokter Penerima</td>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                "<td valign='middle' align='left' width='80%'>"+rs.getString("nm_dokter_penerima")+"</td>"+
                            "</tr>"+
                            "<tr class='isi'>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Anamnesa</td>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                "<td valign='middle' align='left' width='80%'>"+rs.getString("anamnesa").replaceAll("(\r\n|\r|\n|\n\r)","<br>")+"</td>"+
                            "</tr>"+
                            "<tr class='isi'>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Pemeriksaan</td>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                "<td valign='middle' align='left' width='80%'>"+rs.getString("pemeriksaan").replaceAll("(\r\n|\r|\n|\n\r)","<br>")+"</td>"+
                            "</tr>"+
                            "<tr class='isi'>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Diagnosa</td>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                "<td valign='middle' align='left' width='80%'>"+rs.getString("diagnosa").replaceAll("(\r\n|\r|\n|\n\r)","<br>")+"</td>"+
                            "</tr>"+
                            "<tr class='isi'>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Terapi yang telah diberikan</td>"+
                                "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                "<td valign='middle' align='left' width='80%'>"+rs.getString("terapi").replaceAll("(\r\n|\r|\n|\n\r)","<br>")+"</td>"+
                            "</tr>"
                        );

                        
                        LoadHTML.setText(
                            "<html>"+
                              "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                               htmlContent.toString()+
                              "</table>"+
                            "</html>");
                    }
                //akhir
                } catch (Exception e) {
                    System.out.println("Notifikasi : "+e);
                } finally{
                    if(rs!=null){
                        rs.close();
                    }
                    if(ps!=null){
                        ps.close();
                    }
                }
            } catch (Exception e) {
                 System.out.println("Notifikasi : "+e);
            } 
            
        }
    }

    private void isRawat() {
         Sequel.cariIsi("select reg_periksa.no_rkm_medis from reg_periksa where reg_periksa.no_rawat='"+TNoRw.getText()+"' ",TNoRM);
    }

    private void isPsien() {
        Sequel.cariIsi("select pasien.nm_pasien from pasien where pasien.no_rkm_medis='"+TNoRM.getText()+"' ",TPasien);
    }
    
    public void setNoRm(String norwt,Date tgl2) {
        TNoRw.setText(norwt);
        isRawat();
        isPsien(); 
        KdDokPengirim.setText(Sequel.cariIsi("select reg_periksa.kd_dokter from reg_periksa where reg_periksa.no_rawat='"+norwt+"'"));
        TDokterPengirim.setText(dokter.tampil3(KdDokPengirim.getText()));
    }
    
    public void isCek(){
        BtnSimpan1.setEnabled(akses.getrujukan_poli_internal());
        BtnPrint1.setEnabled(akses.getrujukan_poli_internal());
    }
    
     private void isShow(){
        if(ChkAccor.isSelected()==true){
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(internalFrame1.getWidth()-300,HEIGHT));
            TabData.setVisible(true);  
            ChkAccor.setVisible(true);
        }else if(ChkAccor.isSelected()==false){    
            ChkAccor.setVisible(false);
            PanelAccor.setPreferredSize(new Dimension(15,HEIGHT));
            TabData.setVisible(false);
            ChkAccor.setVisible(true);
        }
    }

   private void jam(){
        ActionListener taskPerformer = new ActionListener(){
            private int nilai_jam;
            private int nilai_menit;
            private int nilai_detik;
            public void actionPerformed(ActionEvent e) {
                String nol_jam = "";
                String nol_menit = "";
                String nol_detik = "";
                
                Date now = Calendar.getInstance().getTime();

                // Mengambil nilaj JAM, MENIT, dan DETIK Sekarang
                if(ChkJln.isSelected()==true){
                    nilai_jam = now.getHours();
                    nilai_menit = now.getMinutes();
                    nilai_detik = now.getSeconds();
                }else if(ChkJln.isSelected()==false){
                    nilai_jam =CmbJam.getSelectedIndex();
                    nilai_menit =CmbMenit.getSelectedIndex();
                    nilai_detik =CmbDetik.getSelectedIndex();
                }

                // Jika nilai JAM lebih kecil dari 10 (hanya 1 digit)
                if (nilai_jam <= 9) {
                    // Tambahkan "0" didepannya
                    nol_jam = "0";
                }
                // Jika nilai MENIT lebih kecil dari 10 (hanya 1 digit)
                if (nilai_menit <= 9) {
                    // Tambahkan "0" didepannya
                    nol_menit = "0";
                }
                // Jika nilai DETIK lebih kecil dari 10 (hanya 1 digit)
                if (nilai_detik <= 9) {
                    // Tambahkan "0" didepannya
                    nol_detik = "0";
                }
                // Membuat String JAM, MENIT, DETIK
                String jam = nol_jam + Integer.toString(nilai_jam);
                String menit = nol_menit + Integer.toString(nilai_menit);
                String detik = nol_detik + Integer.toString(nilai_detik);
                // Menampilkan pada Layar
                //tampil_jam.setText("  " + jam + " : " + menit + " : " + detik + "  ");
                CmbJam.setSelectedItem(jam);
                CmbMenit.setSelectedItem(menit);
                CmbDetik.setSelectedItem(detik);
            }
        };
        // Timer
        new Timer(1000, taskPerformer).start();
    }
}
