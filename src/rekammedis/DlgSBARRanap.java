package rekammedis;
import fungsi.WarnaTable;
import fungsi.WarnaTable4;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;

public class DlgSBARRanap extends javax.swing.JDialog {
    private final DefaultTableModel tbModeSbarVerived;
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private Connection koneksi=koneksiDB.condb();
    private PreparedStatement ps,ps2,ps4,ps7;
    private ResultSet rs,rs2;
    private int i=0,j=0;
    private String noRawat="";
    
    /** Creates new form DlgProgramStudi
     * @param parent
     * @param modal */
    public DlgSBARRanap(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
         setSize(1285,674);
        
        HTMLEditorKit kit = new HTMLEditorKit();
        LoadHTML.setEditable(true);
        LoadHTML.setEditorKit(kit);
        LoadHTML.setEditable(true);
        LoadHTML.setEditorKit(kit);
        StyleSheet styleSheet = kit.getStyleSheet();
        styleSheet.addRule(
                ".isi td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 8.5px tahoma;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 8.5px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
        );
        Document doc = kit.createDefaultDocument();
        LoadHTML.setDocument(doc);
        LoadHTML.setDocument(doc);
        
        
        tbModeSbarVerived=new DefaultTableModel(null,new Object[]{
            "P","No.Rawat","No.R.M.","Tgl.Rawat","Jam","Nama Pasien",
            "Situation","Background","Assesment","Recommendation","NIP","Paramedis","Jabatan","NIP","DPJP","Tgl Validasi","Jam Validasi", "Status Validasi","Keteranga Penolakan"}){
             @Override public boolean isCellEditable(int rowIndex, int colIndex){
                boolean a = false;
                if (colIndex==0) {
                    a=true;
                }
                return a;
             }
             Class[] types = new Class[] {
                 java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class,java.lang.Object.class,
                 java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                 java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, 
                 java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,java.lang.Object.class,
                 java.lang.Object.class,java.lang.Object.class,java.lang.Object.class
                 
             };
             @Override
             public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
             }
        };
        tbSbarVerived.setModel(tbModeSbarVerived);
        tbSbarVerived.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbSbarVerived.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 19; i++) {
            TableColumn column = tbSbarVerived.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(20);
            }else if(i==1){
                column.setPreferredWidth(105);
            }else if(i==2){
                column.setPreferredWidth(70);
            }else if(i==3){
                column.setPreferredWidth(70);
            }else if(i==4){
                column.setPreferredWidth(70);
            }else if(i==5){
                column.setPreferredWidth(100);
            }else if(i==6){
                column.setPreferredWidth(190);
            }else if(i==7){
                column.setPreferredWidth(190);
            }else if(i==8){
                column.setPreferredWidth(190);
            }else if(i==9){
                column.setPreferredWidth(180);
            }else if(i==10){
                column.setPreferredWidth(100);
            }else if(i==11){
                column.setPreferredWidth(180);
            }else if(i==12){
                column.setPreferredWidth(100);
            }else if(i==13){
                column.setPreferredWidth(100);
            }else if(i==14){
                column.setPreferredWidth(200);
            }else if(i==15){
                column.setPreferredWidth(100);
            }else if(i==16){
                column.setPreferredWidth(100);
            }else if(i==17){
                column.setPreferredWidth(100);
            }else if(i==18){
                column.setPreferredWidth(300);
            }
        }
        tbSbarVerived.setDefaultRenderer(Object.class, new WarnaTable());
        
        ChkInput.setSelected(true);
        isForm();
    }
    private Dimension screen=Toolkit.getDefaultToolkit().getScreenSize();

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Kd2 = new widget.TextBox();
        internalFrame1 = new widget.InternalFrame();
        TabRiwSbar = new javax.swing.JTabbedPane();
        internalFrame2 = new widget.InternalFrame();
        panelisi1 = new widget.panelisi();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        btnCari = new widget.Button();
        BtnAll = new widget.Button();
        label9 = new widget.Label();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        Scroll = new widget.ScrollPane();
        LoadHTML = new widget.editorpane();
        internalFrame3 = new widget.InternalFrame();
        PanelInput = new javax.swing.JPanel();
        FormInput = new widget.PanelBiasa();
        jLabel20 = new widget.Label();
        scrollPane7 = new widget.ScrollPane();
        Situation = new widget.TextArea();
        jLabel21 = new widget.Label();
        scrollPane8 = new widget.ScrollPane();
        Asesment = new widget.TextArea();
        jLabel22 = new widget.Label();
        scrollPane9 = new widget.ScrollPane();
        Background = new widget.TextArea();
        jLabel24 = new widget.Label();
        scrollPane10 = new widget.ScrollPane();
        Recomendasi = new widget.TextArea();
        Paramedis = new widget.TextBox();
        jLabel23 = new widget.Label();
        jLabel25 = new widget.Label();
        Tglvalidasi = new widget.TextBox();
        DPJP = new widget.TextBox();
        jLabel26 = new widget.Label();
        JamValidasi = new widget.TextBox();
        jLabel27 = new widget.Label();
        JamValidasi1 = new widget.TextBox();
        scrollPane11 = new widget.ScrollPane();
        Keterangan = new widget.TextArea();
        jLabel28 = new widget.Label();
        ChkInput = new widget.CekBox();
        Scroll12 = new widget.ScrollPane();
        tbSbarVerived = new widget.Table();
        panelisi2 = new widget.panelisi();
        jLabel7 = new widget.Label();
        TCari1 = new widget.TextBox();
        btnCari1 = new widget.Button();
        LCount = new widget.Label();
        BtnHapus = new widget.Button();
        BtnKeluar1 = new widget.Button();

        Kd2.setName("Kd2"); // NOI18N
        Kd2.setPreferredSize(new java.awt.Dimension(207, 23));

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ SBAR Perawatan Pasien ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new javax.swing.BoxLayout(internalFrame1, javax.swing.BoxLayout.LINE_AXIS));

        TabRiwSbar.setName("TabRiwSbar"); // NOI18N

        internalFrame2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout());

        panelisi1.setName("panelisi1"); // NOI18N
        panelisi1.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi1.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(160, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelisi1.add(TCari);

        btnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        btnCari.setMnemonic('2');
        btnCari.setToolTipText("Alt+2");
        btnCari.setName("btnCari"); // NOI18N
        btnCari.setPreferredSize(new java.awt.Dimension(28, 23));
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });
        btnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCariKeyPressed(evt);
            }
        });
        panelisi1.add(btnCari);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAllActionPerformed(evt);
            }
        });
        BtnAll.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnAllKeyPressed(evt);
            }
        });
        panelisi1.add(BtnAll);

        label9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        label9.setName("label9"); // NOI18N
        label9.setPreferredSize(new java.awt.Dimension(20, 30));
        panelisi1.add(label9);

        BtnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/b_print.png"))); // NOI18N
        BtnPrint.setMnemonic('T');
        BtnPrint.setText("Cetak");
        BtnPrint.setToolTipText("Alt+T");
        BtnPrint.setName("BtnPrint"); // NOI18N
        BtnPrint.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPrintActionPerformed(evt);
            }
        });
        BtnPrint.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPrintKeyPressed(evt);
            }
        });
        panelisi1.add(BtnPrint);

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
        panelisi1.add(BtnKeluar);

        internalFrame2.add(panelisi1, java.awt.BorderLayout.PAGE_END);

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);

        LoadHTML.setBorder(null);
        LoadHTML.setFocusTraversalPolicyProvider(true);
        LoadHTML.setName("LoadHTML"); // NOI18N
        Scroll.setViewportView(LoadHTML);

        internalFrame2.add(Scroll, java.awt.BorderLayout.CENTER);

        TabRiwSbar.addTab("Riwayat S.B.A.R", internalFrame2);

        internalFrame3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout());

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 300));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 200));
        FormInput.setLayout(null);

        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel20.setText("Situation :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(20, 50, 90, 20);

        scrollPane7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane7.setName("scrollPane7"); // NOI18N

        Situation.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Situation.setColumns(20);
        Situation.setRows(5);
        Situation.setName("Situation"); // NOI18N
        Situation.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                SituationKeyPressed(evt);
            }
        });
        scrollPane7.setViewportView(Situation);

        FormInput.add(scrollPane7);
        scrollPane7.setBounds(20, 70, 330, 90);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel21.setText("Tgl Rwat :");
        jLabel21.setName("jLabel21"); // NOI18N
        FormInput.add(jLabel21);
        jLabel21.setBounds(740, 70, 70, 20);

        scrollPane8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane8.setName("scrollPane8"); // NOI18N

        Asesment.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Asesment.setColumns(20);
        Asesment.setRows(5);
        Asesment.setName("Asesment"); // NOI18N
        Asesment.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AsesmentKeyPressed(evt);
            }
        });
        scrollPane8.setViewportView(Asesment);

        FormInput.add(scrollPane8);
        scrollPane8.setBounds(400, 70, 330, 90);

        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel22.setText("Background :");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(20, 160, 90, 20);

        scrollPane9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane9.setName("scrollPane9"); // NOI18N

        Background.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Background.setColumns(20);
        Background.setRows(5);
        Background.setName("Background"); // NOI18N
        Background.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BackgroundKeyPressed(evt);
            }
        });
        scrollPane9.setViewportView(Background);

        FormInput.add(scrollPane9);
        scrollPane9.setBounds(20, 180, 330, 90);

        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel24.setText("Recomendation");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(400, 160, 290, 20);

        scrollPane10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane10.setName("scrollPane10"); // NOI18N

        Recomendasi.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Recomendasi.setColumns(20);
        Recomendasi.setRows(5);
        Recomendasi.setName("Recomendasi"); // NOI18N
        Recomendasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                RecomendasiKeyPressed(evt);
            }
        });
        scrollPane10.setViewportView(Recomendasi);

        FormInput.add(scrollPane10);
        scrollPane10.setBounds(400, 180, 330, 90);

        Paramedis.setEditable(false);
        Paramedis.setHighlighter(null);
        Paramedis.setName("Paramedis"); // NOI18N
        Paramedis.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ParamedisKeyPressed(evt);
            }
        });
        FormInput.add(Paramedis);
        Paramedis.setBounds(110, 20, 240, 23);

        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel23.setText("Paramediis :");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(20, 20, 80, 20);

        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel25.setText("Dokter DPJP :");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(400, 20, 80, 20);

        Tglvalidasi.setEditable(false);
        Tglvalidasi.setHighlighter(null);
        Tglvalidasi.setName("Tglvalidasi"); // NOI18N
        Tglvalidasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglvalidasiKeyPressed(evt);
            }
        });
        FormInput.add(Tglvalidasi);
        Tglvalidasi.setBounds(820, 70, 170, 23);

        DPJP.setEditable(false);
        DPJP.setHighlighter(null);
        DPJP.setName("DPJP"); // NOI18N
        DPJP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DPJPKeyPressed(evt);
            }
        });
        FormInput.add(DPJP);
        DPJP.setBounds(490, 20, 240, 23);

        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel26.setText("Keterangan Penolakan");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(740, 160, 230, 20);

        JamValidasi.setEditable(false);
        JamValidasi.setHighlighter(null);
        JamValidasi.setName("JamValidasi"); // NOI18N
        JamValidasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamValidasiKeyPressed(evt);
            }
        });
        FormInput.add(JamValidasi);
        JamValidasi.setBounds(820, 100, 170, 23);

        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel27.setText("Jam Rawat :");
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(740, 100, 70, 20);

        JamValidasi1.setEditable(false);
        JamValidasi1.setHighlighter(null);
        JamValidasi1.setName("JamValidasi1"); // NOI18N
        JamValidasi1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JamValidasi1KeyPressed(evt);
            }
        });
        FormInput.add(JamValidasi1);
        JamValidasi1.setBounds(820, 100, 170, 23);

        scrollPane11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane11.setName("scrollPane11"); // NOI18N

        Keterangan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Keterangan.setColumns(20);
        Keterangan.setRows(5);
        Keterangan.setName("Keterangan"); // NOI18N
        Keterangan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeteranganKeyPressed(evt);
            }
        });
        scrollPane11.setViewportView(Keterangan);

        FormInput.add(scrollPane11);
        scrollPane11.setBounds(740, 180, 260, 90);

        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel28.setText("Asessment");
        jLabel28.setName("jLabel28"); // NOI18N
        FormInput.add(jLabel28);
        jLabel28.setBounds(400, 50, 230, 20);

        PanelInput.add(FormInput, java.awt.BorderLayout.CENTER);

        ChkInput.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setMnemonic('I');
        ChkInput.setText(".: Input Data");
        ChkInput.setToolTipText("Alt+I");
        ChkInput.setBorderPainted(true);
        ChkInput.setBorderPaintedFlat(true);
        ChkInput.setFocusable(false);
        ChkInput.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        ChkInput.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        ChkInput.setName("ChkInput"); // NOI18N
        ChkInput.setPreferredSize(new java.awt.Dimension(192, 20));
        ChkInput.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/143.png"))); // NOI18N
        ChkInput.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/145.png"))); // NOI18N
        ChkInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChkInputActionPerformed(evt);
            }
        });
        PanelInput.add(ChkInput, java.awt.BorderLayout.PAGE_END);

        internalFrame3.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        Scroll12.setName("Scroll12"); // NOI18N
        Scroll12.setOpaque(true);

        tbSbarVerived.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbSbarVerived.setName("tbSbarVerived"); // NOI18N
        tbSbarVerived.setRowHeight(30);
        tbSbarVerived.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbSbarVerivedMouseClicked(evt);
            }
        });
        tbSbarVerived.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tbSbarVerivedKeyReleased(evt);
            }
        });
        Scroll12.setViewportView(tbSbarVerived);

        internalFrame3.add(Scroll12, java.awt.BorderLayout.CENTER);

        panelisi2.setName("panelisi2"); // NOI18N
        panelisi2.setPreferredSize(new java.awt.Dimension(100, 56));
        panelisi2.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel7.setText("Key Word :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(70, 23));
        panelisi2.add(jLabel7);

        TCari1.setEditable(false);
        TCari1.setName("TCari1"); // NOI18N
        TCari1.setPreferredSize(new java.awt.Dimension(160, 23));
        TCari1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCari1KeyPressed(evt);
            }
        });
        panelisi2.add(TCari1);

        btnCari1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        btnCari1.setMnemonic('2');
        btnCari1.setToolTipText("Alt+2");
        btnCari1.setName("btnCari1"); // NOI18N
        btnCari1.setPreferredSize(new java.awt.Dimension(28, 23));
        btnCari1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCari1ActionPerformed(evt);
            }
        });
        btnCari1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCari1KeyPressed(evt);
            }
        });
        panelisi2.add(btnCari1);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(50, 30));
        panelisi2.add(LCount);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
        BtnHapus.setIconTextGap(3);
        BtnHapus.setName("BtnHapus"); // NOI18N
        BtnHapus.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnHapusActionPerformed(evt);
            }
        });
        BtnHapus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnHapusKeyPressed(evt);
            }
        });
        panelisi2.add(BtnHapus);

        BtnKeluar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/exit.png"))); // NOI18N
        BtnKeluar1.setMnemonic('K');
        BtnKeluar1.setText("Keluar");
        BtnKeluar1.setToolTipText("Alt+K");
        BtnKeluar1.setName("BtnKeluar1"); // NOI18N
        BtnKeluar1.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnKeluar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnKeluar1ActionPerformed(evt);
            }
        });
        BtnKeluar1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnKeluar1KeyPressed(evt);
            }
        });
        panelisi2.add(BtnKeluar1);

        internalFrame3.add(panelisi2, java.awt.BorderLayout.PAGE_END);

        TabRiwSbar.addTab("Verifikasi S.B.A.R Dokter", internalFrame3);

        internalFrame1.add(TabRiwSbar);

        getContentPane().add(internalFrame1);

        pack();
    }// </editor-fold>//GEN-END:initComponents
/*
private void KdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TKdKeyPressed
    Valid.pindah(evt,BtnCari,Nm);
}//GEN-LAST:event_TKdKeyPressed
*/

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
    }//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            dispose();
        }
    }//GEN-LAST:event_BtnKeluarKeyPressed

private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
     prosesCari();
   
}//GEN-LAST:event_btnCariActionPerformed

private void btnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            btnCariActionPerformed(null);
        }
}//GEN-LAST:event_btnCariKeyPressed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        prosesCari();
    }//GEN-LAST:event_formWindowOpened

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            btnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            btnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
    }//GEN-LAST:event_TCariKeyPressed

    private void TCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCari1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TCari1KeyPressed

    private void btnCari1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCari1ActionPerformed
        tampilSbarVerived();
    }//GEN-LAST:event_btnCari1ActionPerformed

    private void btnCari1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCari1KeyPressed
       
    }//GEN-LAST:event_btnCari1KeyPressed

    private void BtnKeluar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluar1ActionPerformed
        // TODO add your handling code here:
         dispose();
    }//GEN-LAST:event_BtnKeluar1ActionPerformed

    private void BtnKeluar1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluar1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnKeluar1KeyPressed

    private void tbSbarVerivedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbSbarVerivedMouseClicked
        if(tbModeSbarVerived.getRowCount()!=0){
            try {
                getDataPemeriksaanSbar();
            } catch (java.lang.NullPointerException e) {
            }

        }
    }//GEN-LAST:event_tbSbarVerivedMouseClicked
    
    private void getDataPemeriksaanSbar(){
        if(tbSbarVerived.getSelectedRow()!= -1){
            Situation.setText(tbSbarVerived.getValueAt(tbSbarVerived.getSelectedRow(),6).toString());
            Background.setText(tbSbarVerived.getValueAt(tbSbarVerived.getSelectedRow(),7).toString());
            Asesment.setText(tbSbarVerived.getValueAt(tbSbarVerived.getSelectedRow(),8).toString());
            Recomendasi.setText(tbSbarVerived.getValueAt(tbSbarVerived.getSelectedRow(),9).toString());
            Paramedis.setText(tbSbarVerived.getValueAt(tbSbarVerived.getSelectedRow(),11).toString());
            DPJP.setText(tbSbarVerived.getValueAt(tbSbarVerived.getSelectedRow(),14).toString());
            Tglvalidasi.setText(tbSbarVerived.getValueAt(tbSbarVerived.getSelectedRow(),3).toString());
            JamValidasi.setText(tbSbarVerived.getValueAt(tbSbarVerived.getSelectedRow(),4).toString());
            Keterangan.setText(tbSbarVerived.getValueAt(tbSbarVerived.getSelectedRow(),18).toString());
        }
    }
    
    private void tbSbarVerivedKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbSbarVerivedKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_tbSbarVerivedKeyReleased

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnPrintActionPerformed(null);
        }
    }//GEN-LAST:event_BtnPrintKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {

            File g = new File("file2.css");
            BufferedWriter bg = new BufferedWriter(new FileWriter(g));
            bg.write(
                ".isi td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-bottom: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi2 td{font: 11px tahoma;height:12px;background: #ffffff;color:#323232;}"+
                ".isi3 td{border-right: 1px solid #e2e7dd;font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"+
                ".isi4 td{font: 11px tahoma;height:12px;border-top: 1px solid #e2e7dd;background: #ffffff;color:#323232;}"
            );
            bg.close();

            File f = new File("HarianKlasifikasi.html");
            BufferedWriter bw = new BufferedWriter(new FileWriter(f));
            bw.write(LoadHTML.getText().replaceAll("<head>","<head><link href=\"file2.css\" rel=\"stylesheet\" type=\"text/css\" />"+
                "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                "<tr class='isi2'>"+
                "<td valign='top' align='center'>"+
                "<font size='4' face='Tahoma'>"+akses.getnamars()+"</font><br>"+
                akses.getalamatrs()+", "+akses.getkabupatenrs()+", "+akses.getpropinsirs()+"<br>"+
                akses.getkontakrs()+", E-mail : "+akses.getemailrs()+"<br><br>"+
                "</td>"+
                "</tr>"+
                "</table>")
        );
        bw.close();
        Desktop.getDesktop().browse(f.toURI());
        } catch (Exception e) {
            System.out.println("Notifikasi : "+e);
        }

        this.setCursor(Cursor.getDefaultCursor());
    }//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            prosesCari();
        }else{
            Valid.pindah(evt, BtnPrint, BtnKeluar);
        }
    }//GEN-LAST:event_BtnAllKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        prosesCari();
    }//GEN-LAST:event_BtnAllActionPerformed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbSbarVerived.getRowCount()==0){
          JOptionPane.showMessageDialog(null,"Maaf, data sudah habis...!!!!");      
        }else{
            for(i=0;i<tbModeSbarVerived.getRowCount();i++){
                if(tbModeSbarVerived.getValueAt(i,0).toString().equals("true")){
                    if(akses.getkode().equals("Admin Utama")){
                        j=JOptionPane.showConfirmDialog(null, "Hapus Validasi SBAR ????","Konfirmasi",JOptionPane.YES_NO_OPTION);
                        if(j==JOptionPane.YES_OPTION){
                            Sequel.queryu("delete from validasi_pemeriksaan_sbar_ranap where no_rawat='"+tbModeSbarVerived.getValueAt(i,1).toString()+
                                "' and tgl_perawatan='"+tbModeSbarVerived.getValueAt(i,3).toString()+
                                "' and jam_rawat='"+tbModeSbarVerived.getValueAt(i,4).toString()+"' ");
                            tbModeSbarVerived.removeRow(i);
                            i--;
                            bersihForm();
                        }
                    }else{
                        if(akses.getkode().equals(tbModeSbarVerived.getValueAt(i,13).toString())){
                            j=JOptionPane.showConfirmDialog(null, "Hapus Validasi SBAR ????","Konfirmasi",JOptionPane.YES_NO_OPTION);
                            if(j==JOptionPane.YES_OPTION){
                                Sequel.queryu("delete from validasi_pemeriksaan_sbar_ranap where no_rawat='"+tbModeSbarVerived.getValueAt(i,1).toString()+
                                        "' and tgl_perawatan='"+tbModeSbarVerived.getValueAt(i,3).toString()+
                                        "' and jam_rawat='"+tbModeSbarVerived.getValueAt(i,4).toString()+"' ");
                                tbModeSbarVerived.removeRow(i);
                                i--;
                                bersihForm();
                            }
                        }else{
                            JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh dokter/petugas yang bersangkutan..!!");
                        }
                    }
                }
            }
            LCount.setText(""+tbModeSbarVerived.getRowCount());
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        
    }//GEN-LAST:event_BtnHapusKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void RecomendasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RecomendasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_RecomendasiKeyPressed

    private void BackgroundKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BackgroundKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BackgroundKeyPressed

    private void AsesmentKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AsesmentKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_AsesmentKeyPressed

    private void SituationKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SituationKeyPressed

    }//GEN-LAST:event_SituationKeyPressed

    private void ParamedisKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ParamedisKeyPressed
        //Valid.pindah(evt,TKd,TSpek);
    }//GEN-LAST:event_ParamedisKeyPressed

    private void TglvalidasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglvalidasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglvalidasiKeyPressed

    private void DPJPKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DPJPKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DPJPKeyPressed

    private void JamValidasi1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamValidasi1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_JamValidasi1KeyPressed

    private void JamValidasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JamValidasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_JamValidasiKeyPressed

    private void KeteranganKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeteranganKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KeteranganKeyPressed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            DlgSBARRanap dialog = new DlgSBARRanap(new javax.swing.JFrame(), true);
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
    private widget.TextArea Asesment;
    private widget.TextArea Background;
    private widget.Button BtnAll;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnKeluar1;
    private widget.Button BtnPrint;
    private widget.CekBox ChkInput;
    private widget.TextBox DPJP;
    private widget.PanelBiasa FormInput;
    private widget.TextBox JamValidasi;
    private widget.TextBox JamValidasi1;
    private widget.TextBox Kd2;
    private widget.TextArea Keterangan;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private javax.swing.JPanel PanelInput;
    private widget.TextBox Paramedis;
    private widget.TextArea Recomendasi;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll12;
    private widget.TextArea Situation;
    private widget.TextBox TCari;
    private widget.TextBox TCari1;
    private javax.swing.JTabbedPane TabRiwSbar;
    private widget.TextBox Tglvalidasi;
    private widget.Button btnCari;
    private widget.Button btnCari1;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel23;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel26;
    private widget.Label jLabel27;
    private widget.Label jLabel28;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label label9;
    private widget.panelisi panelisi1;
    private widget.panelisi panelisi2;
    private widget.ScrollPane scrollPane10;
    private widget.ScrollPane scrollPane11;
    private widget.ScrollPane scrollPane7;
    private widget.ScrollPane scrollPane8;
    private widget.ScrollPane scrollPane9;
    private widget.Table tbSbarVerived;
    // End of variables declaration//GEN-END:variables

    private  void prosesCari() {
        this.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        try {
            StringBuilder htmlContent = new StringBuilder();
            htmlContent.append(                             
                "<tr class='isi'>"+
                    "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>Tgl.Reg</td>"+
                    "<td valign='middle' bgcolor='#FFFAF8' align='center' width='8%'>No.Rawat</td>"+
//                    "<td valign='middle' bgcolor='#FFFAF8' align='center' width='4%'>No.R.M</td>"+
                    "<td valign='middle' bgcolor='#FFFAF8' align='center' width='14%'>Nama Pasien</td>"+
//                    "<td valign='middle' bgcolor='#FFFAF8' align='center' width='3%'>Status</td>"+
                    "<td valign='middle' bgcolor='#FFFAF8' align='center' width='73%'>S.B.A.R</td>"+
                "</tr>"
            );     
            ps=koneksi.prepareStatement(
                    //"+noRawat+"
                "select reg_periksa.no_rawat,reg_periksa.tgl_registrasi,reg_periksa.no_rkm_medis,pasien.nm_pasien,pasien.jk,concat(reg_periksa.umurdaftar,' ',reg_periksa.sttsumur)as umur, "+
                "reg_periksa.status_lanjut from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis where reg_periksa.no_rawat='"+noRawat+"' "+
                " "+(TCari.getText().trim().equals("")?"":
                "and (reg_periksa.no_rawat like ? or reg_periksa.no_rkm_medis like ? or pasien.nm_pasien like ? or reg_periksa.status_lanjut like ?)")+" order by reg_periksa.tgl_registrasi");
            try {
                if(!TCari.getText().trim().equals("")){
                    ps.setString(1,"%"+TCari.getText().trim()+"%");
                    ps.setString(2,"%"+TCari.getText().trim()+"%");
                    ps.setString(3,"%"+TCari.getText().trim()+"%");
                    ps.setString(4,"%"+TCari.getText().trim()+"%");
                }
                rs=ps.executeQuery();
                while(rs.next()){
                    htmlContent.append(
                        "<tr class='isi'>"+
                            "<td valign='middle' align='center'>"+rs.getString("tgl_registrasi")+"</td>"+
                            "<td valign='middle' align='center'>"+rs.getString("no_rawat")+"</td>"+
//                            "<td valign='middle' align='center'>"+rs.getString("no_rkm_medis")+"</td>"+
                            "<td valign='middle' align='left'>"+rs.getString("nm_pasien")+" / "+rs.getString("jk")+" / "+rs.getString("umur")+"</td>"+
//                            "<td valign='middle' align='center'>"+rs.getString("status_lanjut")+"</td>"+
                            "<td valign='top' align='center'>"+
                                "<table width='100%' border='0' align='center' cellpadding='2px' cellspacing='0'>");
                    try {
                        rs2=koneksi.prepareStatement(
                                "select pemeriksaan_ranap_sbar.tgl_perawatan,pemeriksaan_ranap_sbar.jam_rawat,pemeriksaan_ranap_sbar.situation,"+
                                "pemeriksaan_ranap_sbar.background,pemeriksaan_ranap_sbar.assesment,pemeriksaan_ranap_sbar.recommendation,pemeriksaan_ranap_sbar.nip,pegawai.nama,departemen.nama,dokter.nm_dokter,"+
                                "IFNULL(validasi_pemeriksaan_sbar_ranap.recommendation, pemeriksaan_ranap_sbar.recommendation) AS recommendasi_dokter,validasi_pemeriksaan_sbar_ranap.nik_validator,namavalidator.nama as namavalidator,validasi_pemeriksaan_sbar_ranap.tgl_validasi,validasi_pemeriksaan_sbar_ranap.jam_validasi,validasi_pemeriksaan_sbar_ranap.status_validasi, "+ 
                                "pemeriksaan_ranap_sbar.baca,pemeriksaan_ranap_sbar.konfirmasi from pemeriksaan_ranap_sbar LEFT JOIN validasi_pemeriksaan_sbar_ranap ON validasi_pemeriksaan_sbar_ranap.no_rawat = pemeriksaan_ranap_sbar.no_rawat "+
                                "AND validasi_pemeriksaan_sbar_ranap.tgl_perawatan = pemeriksaan_ranap_sbar.tgl_perawatan AND validasi_pemeriksaan_sbar_ranap.jam_rawat = pemeriksaan_ranap_sbar.jam_rawat inner join dokter on pemeriksaan_ranap_sbar.kd_dokter=dokter.kd_dokter inner join pegawai on pemeriksaan_ranap_sbar.nip=pegawai.nik inner join departemen on pegawai.departemen=departemen.dep_id LEFT JOIN pegawai AS namavalidator ON validasi_pemeriksaan_sbar_ranap.nik_validator=namavalidator.nik where pemeriksaan_ranap_sbar.no_rawat='"+rs.getString("no_rawat")+"' "+
                                "order by pemeriksaan_ranap_sbar.tgl_perawatan DESC,pemeriksaan_ranap_sbar.jam_rawat DESC").executeQuery();
                        if(rs2.next()){
                            htmlContent.append(
                                    "<tr class='isi'>"+
                                        "<td valign='middle' bgcolor='#FFFFF8' align='center' width='10%'>Tanggal</td>"+
                                        "<td valign='middle' align='center'  width=40%' bgcolor='#FFFAF8'>Nama Pegawai</td>"+
                                        "<td valign='middle' align='center'  width=40%' bgcolor='#FFFAF8'>Dokter</td>"+    
                                        "<td valign='middle' bgcolor='#FFFFF8' align='center' width='15%'>Situation</td>"+
                                        "<td valign='middle' bgcolor='#FFFFF8' align='center' width='15%'>Background</td>"+
                                        "<td valign='middle' bgcolor='#FFFFF8' align='center' width='15%'>Asesmen</td>"+
                                        "<td valign='middle' bgcolor='#FFFFF8' align='center' width='15%'>Recommendation</td>"+
                                        "<td valign='middle' bgcolor='#FFFFF8' align='center' width='15%'>Validasi</td>"+
                                    "</tr>");
                            rs2.beforeFirst();
                            while(rs2.next()){
                                String bagian="",stylee="",gbrverif="";
                                
                                bagian=Sequel.cariIsi("SELECT bidang FROM pegawai WHERE nik='"+rs2.getString("nip")+"'");
                                
                                //19960928201806045
                                if(bagian.equals("Medis")){
                                    stylee=" style=' background-color:#f7d4e8 '";
                                }else{
                                    stylee=" style=' background-color:#ccffcc '";
                                }
                                
//                                if(Sequel.cariInteger("select count(validasi_pemeriksaan_sbar_ranap.nik_validator) " +
//                                        "from pemeriksaan_ranap_sbar LEFT JOIN validasi_pemeriksaan_sbar_ranap ON validasi_pemeriksaan_sbar_ranap.no_rawat = pemeriksaan_ranap_sbar.no_rawat AND validasi_pemeriksaan_sbar_ranap.tgl_perawatan = pemeriksaan_ranap_sbar.tgl_perawatan AND validasi_pemeriksaan_sbar_ranap.jam_rawat = pemeriksaan_ranap_sbar.jam_rawat inner join pegawai on pemeriksaan_ranap_sbar.nip=pegawai.nik inner join departemen on pegawai.departemen=departemen.dep_id LEFT JOIN pegawai AS namavalidator ON validasi_pemeriksaan_sbar_ranap.nik_validator=namavalidator.nik where pemeriksaan_ranap_sbar.no_rawat='"+rs.getString("no_rawat")+"' AND validasi_pemeriksaan_sbar_ranap.nik_validator='"+rs2.getString("nik_validator")+"'" +
//                                        "order by pemeriksaan_ranap_sbar.tgl_perawatan DESC,pemeriksaan_ranap_sbar.jam_rawat DESC")>0){
//                                    gbrverif="<img src ='http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/images/verif.png' align='center' width='100' height='50'/";
//                                }else{
//                                    gbrverif="<img src ='http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/images/notverif.png' align='center' width='100' height='50'/";
//                                }
                                //String Verif = Sequel.cariIsi("SELECT validasi_pemeriksaan_sbar_ranap.status_validasi FROM validasi_pemeriksaan_sbar_ranap WHERE no_rawat='"+rs.getString("no_rawat")+"' and validasi_pemeriksaan_sbar_ranap.nik_validator='"+rs2.getString("nik_validator")+"'");
                                
//                                String Verif = Sequel.cariIsi("SELECT validasi_pemeriksaan_sbar_ranap.status_validasi " +
//                                                                "FROM validasi_pemeriksaan_sbar_ranap " +
//                                                                "WHERE no_rawat = ? AND validasi_pemeriksaan_sbar_ranap.nik_validator = ?",
//                                                                rs.getString("no_rawat"), rs2.getString("nik_validator"));
//                                
                                String Verif = Sequel.cariIsi("SELECT validasi_pemeriksaan_sbar_ranap.status_validasi FROM validasi_pemeriksaan_sbar_ranap WHERE no_rawat='"+rs.getString("no_rawat")+"' and validasi_pemeriksaan_sbar_ranap.nik_validator='"+rs2.getString("nik_validator")+"'");
                                
                                if("Reject".equals(Verif)){
                                    gbrverif="<img src ='http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/images/reject.png' align='center' width='100' height='50'/";
                                }if("Validasi".equals(Verif)){
                                    gbrverif="<img src ='http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/images/verif.png' align='center' width='100' height='50'/";
                                }else{
                                    gbrverif="<img src ='http://"+koneksiDB.HOSTHYBRIDWEB()+":"+koneksiDB.PORTWEB()+"/"+koneksiDB.HYBRIDWEB()+"/images/notverif.png' align='center' width='100' height='50'/";
                                }
//                                 System.out.println("Notif Rekening : "+stylee);
//                                 System.out.println("Notif Rekening : "+rs2.getString("nik"));
                                //2021/04/18/000056
                                 htmlContent.append(                             
                                    "<tr class='isi'  >"+
                                        "<td align='center' "+stylee+" >"+rs2.getString("tgl_perawatan")+"<br>"+rs2.getString("jam_rawat")+"</td>"+
                                        "<td valign='top'  "+stylee+" >"+rs2.getString("nama")+"<br>"+"("+rs2.getString("departemen.nama")+")</td>"+
                                        "<td align='left' "+stylee+" >"+rs2.getString("nm_dokter")+"</td>"+
                                        "<td align='left' "+stylee+" >"+rs2.getString("situation")+"</td>"+
                                        "<td align='left' "+stylee+">"+rs2.getString("background")+"</td>"+
                                        "<td align='left' "+stylee+">"+rs2.getString("assesment")+"</td>"+
                                        "<td align='left' "+stylee+">"+rs2.getString("recommendasi_dokter")+"</td>"+
                                        "<td align='left' "+stylee+" "+gbrverif+">"+"<br>"+rs2.getString("namavalidator")+"<br>"+rs2.getString("tgl_validasi")+"<br>"+rs2.getString("jam_validasi")+"</td>"+
                                    "</tr>"
                                 ); 
                            } 
                        }       
                    } catch (Exception e) {
                        System.out.println("Notifikasi : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                    }
                    htmlContent.append(
                                "</table>"+
                            "</td>"+
                        "</tr>"
                    );
                }
            } catch (Exception e) {
                System.out.println("Notif : "+e);
            } finally{
                if(rs!=null){
                    rs.close();
                }
                if(ps!=null){
                    ps.close();
                }
            }
            
            LoadHTML.setText(
                    "<html>"+
                      "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"+
                       htmlContent.toString()+
                      "</table>"+
                    "</html>");
        } catch (Exception e) {
            System.out.println("laporan.DlgRL4A.prosesCari() 5 : "+e);
        } 
        this.setCursor(Cursor.getDefaultCursor());
        
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,300));
            FormInput.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            FormInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnPrint.setEnabled(akses.getdata_resume_pasien());
        BtnHapus.setEnabled(akses.getdata_resume_pasien());
    }
    
    public void setNoRawat(String x,String y)
    {
        this.noRawat=x;
        TCari.setText(y);
        TCari1.setText(y);
        prosesCari();
        tampilSbarVerived();
    }

    public void tampil() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
    private void tampilSbarVerived(){
        Valid.tabelKosong(tbModeSbarVerived);
        try {
            ps7 = koneksi.prepareStatement("select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,validasi_pemeriksaan_sbar_ranap.tgl_perawatan, " 
                                    +"validasi_pemeriksaan_sbar_ranap.jam_rawat,pasien.nm_pasien, validasi_pemeriksaan_sbar_ranap.situation, " 
                                    +"validasi_pemeriksaan_sbar_ranap.background,validasi_pemeriksaan_sbar_ranap.assesment,validasi_pemeriksaan_sbar_ranap.recommendation, "
                                    +"validasi_pemeriksaan_sbar_ranap.nik,pegawai.nama,pegawai.jbtn,validasi_pemeriksaan_sbar_ranap.nik_validator,dokter.nm_dokter, validasi_pemeriksaan_sbar_ranap.tgl_validasi,validasi_pemeriksaan_sbar_ranap.jam_validasi, " 
                                    +"validasi_pemeriksaan_sbar_ranap.status_validasi,validasi_pemeriksaan_sbar_ranap.ket_penolakan from pasien inner join reg_periksa on reg_periksa.no_rkm_medis=pasien.no_rkm_medis " 
                                    +"inner join validasi_pemeriksaan_sbar_ranap on validasi_pemeriksaan_sbar_ranap.no_rawat=reg_periksa.no_rawat " 
                                    +"inner join dokter on validasi_pemeriksaan_sbar_ranap.nik_validator=dokter.kd_dokter " 
                                    +"inner join pegawai on validasi_pemeriksaan_sbar_ranap.nik=pegawai.nik where " 
                                    +"validasi_pemeriksaan_sbar_ranap.no_rawat like ? order by validasi_pemeriksaan_sbar_ranap.tgl_perawatan DESC,validasi_pemeriksaan_sbar_ranap.jam_rawat DESC");
            try {
                ps7.setString(1, "%" + TCari1.getText() + "%");
                rs = ps7.executeQuery();
                while (rs.next()) {
                    tbModeSbarVerived.addRow(new Object[]{
                        false, rs.getString(1), rs.getString(2), rs.getString(3),
                        rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7),
                        rs.getString(8), rs.getString(9), rs.getString(10), rs.getString(11),
                        rs.getString(12),rs.getString(13),rs.getString(14),rs.getString(15),
                        rs.getString(16),rs.getString(17),rs.getString(18)
                    });
                }
            } catch (Exception e) {
                System.out.println("Notifikasi 1: " + e);
            } finally {
                if (rs != null) {
                    rs.close();
                }
                if (ps4 != null) {
                    ps4.close();
                }
            }
        } catch (Exception e) {
            System.out.println("Notifikasi 2 : " + e);
        }
        LCount.setText("" + tbModeSbarVerived.getRowCount());
    }
    
    private void bersihForm(){
        Paramedis.setText("");
        DPJP.setText("");
        Situation.setText("");
        Background.setText("");
        Recomendasi.setText("");
        Asesment.setText("");
        Tglvalidasi.setText("");
        JamValidasi.setText("");
    }
    
}
