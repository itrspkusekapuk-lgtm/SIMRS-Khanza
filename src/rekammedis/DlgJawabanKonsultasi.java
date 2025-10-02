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
public final class DlgJawabanKonsultasi extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private String diagnosa="",diagnosa2="",keluar="",status="",tgl="",sql="",nmpoli="",nmpoli2="";
    private PreparedStatement psobat,ps,ps2,ps3,ps4;
    private ResultSet rs,rs2,rs3,rs4;
    private int i=0,jmljawaban=0;
    private DlgCariPenyakit penyakit=new DlgCariPenyakit(null,false);
    private StringBuilder htmlContent,htmlContent2;
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public DlgJawabanKonsultasi(java.awt.Frame parent, boolean modal) {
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

        
        dokter.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter.getTable().getSelectedRow()!= -1){
                    KdDokPengirim.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    TDokterPengirim.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                }   
                KdDokPengirim.requestFocus();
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
        HTMLEditorKit kit2 = new HTMLEditorKit();
        LoadHTML.setEditable(true);
        LoadHTML.setEditorKit(kit);
        LoadHTMLJawaban.setEditable(true);
        LoadHTMLJawaban.setEditorKit(kit2);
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
        
        StyleSheet styleSheet2 = kit2.getStyleSheet();
        styleSheet2.addRule(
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
        Document doc2 = kit2.createDefaultDocument();
        LoadHTML.setDocument(doc);
        LoadHTMLJawaban.setDocument(doc2);
        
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
        jLabel4 = new widget.Label();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        jLabel5 = new widget.Label();
        KdDokPengirim = new widget.TextBox();
        btnDokter = new widget.Button();
        TDokterPengirim = new widget.TextBox();
        jLabel6 = new widget.Label();
        PanelAccor = new widget.PanelBiasa();
        ChkAccor = new widget.CekBox();
        TabData = new javax.swing.JTabbedPane();
        FormPhoto = new widget.PanelBiasa();
        Scroll4 = new widget.ScrollPane();
        LoadHTML = new widget.editorpane();
        JawabanKonsul = new widget.PanelBiasa();
        Scroll5 = new widget.ScrollPane();
        LoadHTMLJawaban = new widget.editorpane();
        panelGlass6 = new widget.panelisi();
        BtnPrint1 = new widget.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Jawaban Surat Rujukan / Konsutasi ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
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
        R1.setText("5 Riwayat Konsultasi");
        R1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        R1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        R1.setName("R1"); // NOI18N
        R1.setPreferredSize(new java.awt.Dimension(160, 23));
        R1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                R1ActionPerformed(evt);
            }
        });
        panelGlass9.add(R1);

        R2.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.pink));
        buttonGroup1.add(R2);
        R2.setText("Tgl Konsultasi :");
        R2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        R2.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        R2.setName("R2"); // NOI18N
        R2.setPreferredSize(new java.awt.Dimension(110, 23));
        R2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                R2ActionPerformed(evt);
            }
        });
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
        NoRujukan.setBounds(110, 40, 570, 23);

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

        btnDokter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        btnDokter.setMnemonic('2');
        btnDokter.setToolTipText("Alt+2");
        btnDokter.setEnabled(false);
        btnDokter.setName("btnDokter"); // NOI18N
        btnDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDokterActionPerformed(evt);
            }
        });
        FormInput.add(btnDokter);
        btnDokter.setBounds(400, 70, 28, 23);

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

        jLabel6.setText("Nomor :");
        jLabel6.setName("jLabel6"); // NOI18N
        FormInput.add(jLabel6);
        jLabel6.setBounds(0, 43, 100, 20);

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

        JawabanKonsul.setBackground(new java.awt.Color(255, 255, 255));
        JawabanKonsul.setBorder(null);
        JawabanKonsul.setName("JawabanKonsul"); // NOI18N
        JawabanKonsul.setPreferredSize(new java.awt.Dimension(400, 700));
        JawabanKonsul.setLayout(new java.awt.BorderLayout());

        Scroll5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        Scroll5.setName("Scroll5"); // NOI18N
        Scroll5.setOpaque(true);
        Scroll5.setPreferredSize(new java.awt.Dimension(400, 400));

        LoadHTMLJawaban.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        LoadHTMLJawaban.setName("LoadHTMLJawaban"); // NOI18N
        Scroll5.setViewportView(LoadHTMLJawaban);

        JawabanKonsul.add(Scroll5, java.awt.BorderLayout.CENTER);

        panelGlass6.setBorder(null);
        panelGlass6.setName("panelGlass6"); // NOI18N
        panelGlass6.setPreferredSize(new java.awt.Dimension(115, 40));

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

        JawabanKonsul.add(panelGlass6, java.awt.BorderLayout.PAGE_END);

        TabData.addTab("Jawaban Konsultasi", JawabanKonsul);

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

    private void TDokterPengirimKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TDokterPengirimKeyPressed
        //Valid.pindah(evt,TKd,TSpek);
    }//GEN-LAST:event_TDokterPengirimKeyPressed

    private void btnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDokterActionPerformed
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setVisible(true);
    }//GEN-LAST:event_btnDokterActionPerformed

    private void KdDokPengirimKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdDokPengirimKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            TDokterPengirim.setText(dokter.tampil3(KdDokPengirim.getText()));
        }else if(evt.getKeyCode()==KeyEvent.VK_UP){
            btnDokterActionPerformed(null);
        }else{
            
        }
    }//GEN-LAST:event_KdDokPengirimKeyPressed

    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRMKeyPressed
        // Valid.pindah(evt, TNm, BtnSimpan);
    }//GEN-LAST:event_TNoRMKeyPressed

    private void TPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasienKeyPressed

    }//GEN-LAST:event_TPasienKeyPressed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
            isPsien();
        }else{
           
        }
    }//GEN-LAST:event_TNoRwKeyPressed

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

    private void R2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_R2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_R2ActionPerformed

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

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgJawabanKonsultasi dialog = new DlgJawabanKonsultasi(new javax.swing.JFrame(), true);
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
    private widget.Button BtnCari1;
    private widget.Button BtnKeluar;
    private widget.Button BtnPrint1;
    private widget.CekBox ChkAccor;
    private widget.PanelBiasa FormInput;
    private widget.PanelBiasa FormPhoto;
    private widget.PanelBiasa JawabanKonsul;
    private widget.TextBox KdDokPengirim;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private widget.editorpane LoadHTMLJawaban;
    private widget.TextBox NoRujukan;
    private widget.PanelBiasa PanelAccor;
    private javax.swing.JPanel PanelInput;
    private widget.RadioButton R1;
    private widget.RadioButton R2;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll4;
    private widget.ScrollPane Scroll5;
    private widget.TextBox TDokterPengirim;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private javax.swing.JTabbedPane TabData;
    private widget.Tanggal Tgl1;
    private widget.Tanggal Tgl2;
    private widget.Button btnDokter;
    private javax.swing.ButtonGroup buttonGroup1;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel4;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private javax.swing.JPanel jPanel3;
    private widget.Label label18;
    private widget.panelisi panelGlass6;
    private widget.panelisi panelGlass9;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{  
       
            if(R1.isSelected()==true){
                ps=koneksi.prepareStatement(
                    "select rujukan_internal_customrsms.nomor,rujukan_internal_customrsms.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,rujukan_internal_customrsms.tgl_rujuk,rujukan_internal_customrsms.jam_rujuk," +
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
                    "where reg_periksa.no_rkm_medis=? and rujukan_internal_customrsms.dokter_pengirim=? order by rujukan_internal_customrsms.tgl_rujuk DESC,rujukan_internal_customrsms.jam_rujuk DESC limit 5");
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
                    "where reg_periksa.no_rkm_medis=? and rujukan_internal_customrsms.dokter_pengirim=? and jawaban_rujukan_internal_customrsms.tgl_jawab between ? and ? order by rujukan_internal_customrsms.tgl_rujuk DESC,rujukan_internal_customrsms.jam_rujuk DESC");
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
//        Valid.autoNomer3("select ifnull(MAX(CONVERT(RIGHT(rujukan_internal_customrsms.nomor,3),signed)),0) from rujukan_internal_customrsms where rujukan_internal_customrsms.tgl_rujuk='"+Valid.SetTgl(DTPRujuk.getSelectedItem()+"")+"' ",
//                "RJ"+DTPRujuk.getSelectedItem().toString().substring(6,10)+DTPRujuk.getSelectedItem().toString().substring(3,5)+DTPRujuk.getSelectedItem().toString().substring(0,2),3,NoRujukan);
        NoRujukan.requestFocus();
    }

    public void load(String param) {
        if(! param.equals("")){
            KdDokPengirim.setText(param);   
            KdDokPengirim.setEditable(false);
            btnDokter.setEnabled(false);
            TDokterPengirim.setText(dokter.tampil3(param));
        }else if(param.equals("")){
            KdDokPengirim.setText("");   
            KdDokPengirim.setEditable(true);
            btnDokter.setEnabled(true);
        }
    }

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            NoRujukan.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            try {
                ps=koneksi.prepareStatement(
                    "select rujukan_internal_customrsms.nomor,rujukan_internal_customrsms.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,rujukan_internal_customrsms.tgl_rujuk,rujukan_internal_customrsms.jam_rujuk," +
                    "rujukan_internal_customrsms.anamnesa,rujukan_internal_customrsms.pemeriksaan," +
                    "rujukan_internal_customrsms.diagnosa,rujukan_internal_customrsms.terapi," +
                    "rujukan_internal_customrsms.dokter_penerima,dr_penerima.nm_dokter as nm_dokter_penerima," +
                    "rujukan_internal_customrsms.dokter_pengirim, dr_pengirim.nm_dokter as nm_dokter_pegirim " +
                    "from rujukan_internal_customrsms  " +
                    "inner join reg_periksa   " +
                    "inner join pasien " +
                    "inner join dokter as dr_penerima  " +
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
                       "select poliklinik.nm_poli from reg_periksa " +
                       "INNER JOIN poliklinik " +
                       "on reg_periksa.kd_poli=poliklinik.kd_poli " +
                       "where reg_periksa.no_rawat=?");

                 ps4=koneksi.prepareStatement(
                   "select jawaban_rujukan_internal_customrsms.no_rawat,jawaban_rujukan_internal_customrsms.diagnosa,jawaban_rujukan_internal_customrsms.pemeriksaan,jawaban_rujukan_internal_customrsms.terapi,jawaban_rujukan_internal_customrsms.tgl_jawab,jawaban_rujukan_internal_customrsms.jam_jawab,dokter3.nm_dokter as jdokter_pengirim, dokter4.nm_dokter as jdokter_penerima from jawaban_rujukan_internal_customrsms inner join dokter as dokter3 " +
                   "inner join dokter as dokter4 on jawaban_rujukan_internal_customrsms.dokter_pengirim=dokter3.kd_dokter " +
                   "and jawaban_rujukan_internal_customrsms.dokter_penerima=dokter4.kd_dokter WHERE jawaban_rujukan_internal_customrsms.nomor=?");

                     try {
                        ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                        ps2.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
                        ps4.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                        rs=ps.executeQuery();
                        rs2=ps2.executeQuery();
                        rs4=ps4.executeQuery();


                        nmpoli="";
                        if(rs2.next()){
                              nmpoli=rs2.getString("nm_poli");
                        }

                        if(rs.next()){
                            htmlContent = new StringBuilder();
                            htmlContent.append(
                                "<tr class='isi'>"+
                                    "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Tgl Konsultasi</td>"+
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
                        
                        jmljawaban=Sequel.cariInteger("select count(jawaban_rujukan_internal_customrsms.nomor) from jawaban_rujukan_internal_customrsms where jawaban_rujukan_internal_customrsms.nomor=?",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                        if(jmljawaban > 0){
                            if(rs4.next()){
                                try {
                                    ps3.setString(1,rs4.getString("no_rawat"));
                                    rs3=ps3.executeQuery();
                                    nmpoli2="";
                                    if(rs3.next()){
                                        nmpoli2=rs3.getString("nm_poli");
                                    }
                                } catch (Exception e) {
                                }
                                //SHOW JAWABAN KONSUL
                                htmlContent2 = new StringBuilder();
                                htmlContent2.append(
                                        "<tr class='isi'>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Tgl Jawaban</td>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                            "<td valign='middle' align='left' width='80%'>"+rs4.getString("tgl_jawab")+"</td>"+
                                        "</tr>"+
                                        "<tr class='isi'>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Dokter Pengirim Jawaban</td>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                            "<td valign='middle' align='left' width='80%'>"+rs4.getString("jdokter_pengirim")+"    ( "+nmpoli2+" )"+"</td>"+
                                        "</tr>"+
                                        "<tr class='isi'>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Dokter Penerima Jawaban</td>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                            "<td valign='middle' align='left' width='80%'>"+rs4.getString("jdokter_penerima")+"</td>"+
                                        "</tr>"+
                                        "<tr class='isi'>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Diagnosa</td>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                            "<td valign='middle' align='left' width='80%'>"+rs4.getString("diagnosa").replaceAll("(\r\n|\r|\n|\n\r)","<br>")+"</td>"+
                                        "</tr>"+
                                        "<tr class='isi'>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Pemeriksaan</td>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                            "<td valign='middle' align='left' width='80%'>"+rs4.getString("pemeriksaan").replaceAll("(\r\n|\r|\n|\n\r)","<br>")+"</td>"+
                                        "</tr>"+
                                        "<tr class='isi'>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='left' width='15%'>Terapi yang telah diberikan</td>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>:</td>"+
                                            "<td valign='middle' align='left' width='80%'>"+rs4.getString("terapi").replaceAll("(\r\n|\r|\n|\n\r)","<br>")+"</td>"+
                                        "</tr>"
                                );

                             LoadHTMLJawaban.setText(
                                "<html>"+
                                  "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                   htmlContent2.toString()+
                                  "</table>"+
                                "</html>");
                            }
                        }else{
                            htmlContent2 = new StringBuilder();
                            htmlContent2.append(
                                        "<tr class='isi'>"+
                                            "<td valign='middle' bgcolor='#FFFAF8' align='center' width='100%'>Belum Ada Jawaban</td>"+
                                        "</tr>"
                                    );
                             LoadHTMLJawaban.setText(
                                    "<html>"+
                                      "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                                       htmlContent2.toString()+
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
//        Anamnesa.setText(Sequel.cariIsi("select pemeriksaan_ralan.keluhan from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat='"+norwt+"'"));
//        Diagnosa.setText(Sequel.cariIsi("select pemeriksaan_ralan.penilaian from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat='"+norwt+"'"));
//        Pemeriksaan.setText(Sequel.cariIsi("select pemeriksaan_ralan.pemeriksaan from pemeriksaan_ralan where pemeriksaan_ralan.no_rawat='"+norwt+"'"));
//        ChkInput.setSelected(true);
    }
    
//    private void isForm(){
//        if(ChkInput.isSelected()==true){
//            ChkInput.setVisible(false);
//            PanelInput.setPreferredSize(new Dimension(WIDTH,320));
//            FormInput.setVisible(true);      
//            ChkInput.setVisible(true);
//        }else if(ChkInput.isSelected()==false){           
//            ChkInput.setVisible(false);            
//            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
//            FormInput.setVisible(false);      
//            ChkInput.setVisible(true);
//        }
//    }
//    
    public void isCek(){
//        BtnPrint1.setEnabled(akses.getrujukan_poli_internal());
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

   
}
