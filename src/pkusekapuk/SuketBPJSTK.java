/*
 * Kontribusi dari Abdul Wahid, RSUD Cipayung Jakarta Timur
 */


package pkusekapuk;

import rekammedis.*;
import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.Document;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.text.html.StyleSheet;
import kepegawaian.DlgCariDokter;


/**
 *
 * @author perpustakaan
 */
public final class SuketBPJSTK extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private RMCariTriase caritriaseigd=new RMCariTriase(null,false);
    private RMCariTriaseSekunder caritriaseigdsekunder=new RMCariTriaseSekunder(null,false);
    private RMCariTriaseTTV caritriaseigdttv=new RMCariTriaseTTV(null,false);
    private RMCariKeluhan carikeluhanralan=new RMCariKeluhan(null,false);
    private RMCariTTVKeperawaranRalan carittvkepralan=new RMCariTTVKeperawaranRalan(null,false);
    private StringBuilder htmlContent;
    private String finger="";
    private String komplikasi,ket_komplikasi,hasil_tanpa_cacat,hasil_cacat_anatomi,ket_cacat_anatiomi,hasil_cacat_fungsi,
            ket_hasil_cacat_fungsi_1,ket_hasil_cacat_fungsi_2,ket_hasil_cacat_fungsi_3,
            prothesa,
            ket_prothesa,
            orthesa,
            ket_orthesa,
            tgl_meninggal,
            jam_meninggal,
            sembuh_biasa,
            ket_sembuh_biasa,
            sembuh_ringan,
            ket_sembuh_ringan,
            tidak_bekerja,
            tgl_prw1,tgl_prw2,
            tgl_rehat1,tgl_rehat2;
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public SuketBPJSTK(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat",
            "No.RM",
            "Nama Pasien",
            "Tgl.Lahir",
            "J.K.",
            "No Peserta BPJS TK",
            "NIK",
            "Pemberi Kerja",
            "Tgl Kecelakaan",
            "Tgl Pemeriksaaan",
            "Anamnesa",
            "Pemeriksaan Fisik",
            "Tata Laksana",
            "Diagnosa",
            "Komplikasi",
            "Ket Komplikasi",
            "Sembuh Tanpa Cacat",
            "Cacat Anatomi",
            "Ket Cacat Anatomi",
            "Cacat Fungsi",
            "Ket Cacat Fungsi 1",
            "Ket Cacat Fungsi 2",
            "Ket Cacat Fungsi 3",
            "Prothesa",
            "Ket Prothesa",
            "Orothesa",
            "Ket Orothesa",
            "Tgl Meninggal",
            "Jam Meninggal",
            "Sembuh Biasa",
            "Ket Sembuh Biasa",
            "Sembuh Ringan",
            "Ket Sembuh Ringan",
            "Tidak Dapat Bekerja",
            "Tgl Awal Pengobatan",
            "Tgl Akhir Pengobatan",
            "Tgl Awal Istirahat",
            "Tgl Akhor Istirahat",
            "Ket Lain-lain",
            "Kode Dokter",
            "Dokter",
            "Jenis Dokter"
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        
        tbObat.setModel(tabMode);
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 42; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(70);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(65);
            }else if(i==4){
                column.setPreferredWidth(55);
            }else if(i==5){
                column.setPreferredWidth(150);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(200);
            }else if(i==8){
                column.setPreferredWidth(80);
            }else if(i==9){
                column.setPreferredWidth(80);
            }else if(i==10){
                column.setPreferredWidth(300);
            }else if(i==11){
                column.setPreferredWidth(300);
            }else if(i==12){
                column.setPreferredWidth(300);
            }else if(i==13){
                column.setPreferredWidth(300);
            }else if(i==14){
                column.setPreferredWidth(100);
            }else if(i==15){
                column.setPreferredWidth(100);
            }else if(i==16){
                column.setPreferredWidth(100);
            }else if(i==17){
                column.setPreferredWidth(100);
            }else if(i==18){
                column.setPreferredWidth(100);
            }else if(i==19){
                column.setPreferredWidth(100);
            }else if(i==20){
                column.setPreferredWidth(100);
            }else if(i==21){
                column.setPreferredWidth(100);
            }else if(i==22){
                column.setPreferredWidth(100);
            }else if(i==23){
                column.setPreferredWidth(100);
            }else if(i==24){
                column.setPreferredWidth(100);
            }else if(i==25){
                column.setPreferredWidth(100);
            }else if(i==26){
                column.setPreferredWidth(100);
            }else if(i==27){
                column.setPreferredWidth(100);
            }else if(i==28){
                column.setPreferredWidth(100);
            }else if(i==29){
                column.setPreferredWidth(100);
            }else if(i==30){
                column.setPreferredWidth(100);
            }else if(i==31){
                column.setPreferredWidth(100);
            }else if(i==32){
                column.setPreferredWidth(100);
            }else if(i==33){
                column.setPreferredWidth(100);
            }else if(i==34){
                column.setPreferredWidth(100);
            }else if(i==35){
                column.setPreferredWidth(100);
            }else if(i==36){
                column.setPreferredWidth(100);
            }else if(i==37){
                column.setPreferredWidth(100);
            }else if(i==38){
                column.setPreferredWidth(100);
            }else if(i==39){
                column.setPreferredWidth(80);
            }else if(i==40){
                column.setPreferredWidth(200);
            }else if(i==41){
                column.setPreferredWidth(100);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        NoPeserta.setDocument(new batasInput((int)50).getKata(NoPeserta));
        TCari.setDocument(new batasInput((int)100).getKata(TCari));
        
        if(koneksiDB.CARICEPAT().equals("aktif")){
            TCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener(){
                @Override
                public void insertUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
                @Override
                public void removeUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
                @Override
                public void changedUpdate(DocumentEvent e) {
                    if(TCari.getText().length()>2){
                        tampil();
                    }
                }
            });
        }
        
        dokter.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(dokter.getTable().getSelectedRow()!= -1){
                    KdDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    NmDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    KdDokter.requestFocus();
                }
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
        
        
        caritriaseigd.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(caritriaseigd.getTable().getSelectedRow()!= -1){
                    Anamnesa.append(caritriaseigd.getTable().getValueAt(caritriaseigd.getTable().getSelectedRow(),2).toString()+",");
                    Anamnesa.requestFocus();
                }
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
        
        caritriaseigdsekunder.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(caritriaseigdsekunder.getTable().getSelectedRow()!= -1){
                    Anamnesa.append(caritriaseigdsekunder.getTable().getValueAt(caritriaseigdsekunder.getTable().getSelectedRow(),2).toString()+",");
                    Anamnesa.requestFocus();
                }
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
        
        carikeluhanralan.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(carikeluhanralan.getTable().getSelectedRow()!= -1){
                    Anamnesa.append(carikeluhanralan.getTable().getValueAt(carikeluhanralan.getTable().getSelectedRow(),2).toString()+",");
                    Anamnesa.requestFocus();
                }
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
        
        caritriaseigdttv.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
               if(caritriaseigdttv.getTable().getSelectedRow()!= -1){
                    PemriksaanFisik.append(
                    "Suhu : "+caritriaseigdttv.getTable().getValueAt(caritriaseigdttv.getTable().getSelectedRow(),2).toString()+"°C ,\n"+
                    "Nyeri : "+caritriaseigdttv.getTable().getValueAt(caritriaseigdttv.getTable().getSelectedRow(),3).toString()+",\n"+
                    "TD : "+caritriaseigdttv.getTable().getValueAt(caritriaseigdttv.getTable().getSelectedRow(),4).toString()+",\n"+
                    "Nadi : "+caritriaseigdttv.getTable().getValueAt(caritriaseigdttv.getTable().getSelectedRow(),5).toString()+",\n"+
                    "SPO² : "+caritriaseigdttv.getTable().getValueAt(caritriaseigdttv.getTable().getSelectedRow(),6).toString()+"% ,\n"+
                    "RR : "+caritriaseigdttv.getTable().getValueAt(caritriaseigdttv.getTable().getSelectedRow(),7).toString()+",\n");
                    PemriksaanFisik.requestFocus();
                }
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
        
        carittvkepralan.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
               if(carittvkepralan.getTable().getSelectedRow()!= -1){
                    PemriksaanFisik.append(
                    "Suhu : "+carittvkepralan.getTable().getValueAt(carittvkepralan.getTable().getSelectedRow(),2).toString()+"°C ,\n"+
                    "TD : "+carittvkepralan.getTable().getValueAt(carittvkepralan.getTable().getSelectedRow(),3).toString()+",\n"+
                    "Nadi : "+carittvkepralan.getTable().getValueAt(carittvkepralan.getTable().getSelectedRow(),4).toString()+",\n"+
                    "RR : "+carittvkepralan.getTable().getValueAt(carittvkepralan.getTable().getSelectedRow(),5).toString()+",\n");
                    PemriksaanFisik.requestFocus();
                }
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
    }


    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LoadHTML = new widget.editorpane();
        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnCetakSuket = new javax.swing.JMenuItem();
        buttonGroup1 = new javax.swing.ButtonGroup();
        internalFrame1 = new widget.InternalFrame();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        BtnAll = new widget.Button();
        BtnKeluar = new widget.Button();
        TabRawat = new javax.swing.JTabbedPane();
        internalFrame2 = new widget.InternalFrame();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        label14 = new widget.Label();
        KdDokter = new widget.TextBox();
        NmDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        Jk = new widget.TextBox();
        jLabel10 = new widget.Label();
        jLabel11 = new widget.Label();
        jLabel37 = new widget.Label();
        NoPeserta = new widget.TextBox();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel33 = new widget.Label();
        label11 = new widget.Label();
        TglAsuhan = new widget.Tanggal();
        jLabel38 = new widget.Label();
        NIK = new widget.TextBox();
        label12 = new widget.Label();
        TglKecelakaan = new widget.Tanggal();
        PemberiKerja = new widget.TextBox();
        jLabel34 = new widget.Label();
        scrollPane14 = new widget.ScrollPane();
        Anamnesa = new widget.TextArea();
        jLabel35 = new widget.Label();
        scrollPane15 = new widget.ScrollPane();
        PemriksaanFisik = new widget.TextArea();
        jLabel36 = new widget.Label();
        scrollPane16 = new widget.ScrollPane();
        Tatalaksana = new widget.TextArea();
        jLabel39 = new widget.Label();
        KetKomplikasi = new widget.TextBox();
        jLabel40 = new widget.Label();
        Diagnosa = new widget.TextBox();
        jLabel43 = new widget.Label();
        OPHasil1 = new javax.swing.JCheckBox();
        jLabel44 = new widget.Label();
        OPHasil2 = new javax.swing.JCheckBox();
        jLabel45 = new widget.Label();
        OPHasil3 = new javax.swing.JCheckBox();
        jLabel46 = new widget.Label();
        KetCacat = new widget.TextBox();
        jLabel47 = new widget.Label();
        KetCacatFungsi1 = new widget.TextBox();
        KetCacatFungsi2 = new widget.TextBox();
        KetCacatFungsi3 = new widget.TextBox();
        jLabel48 = new widget.Label();
        OPHasil4 = new javax.swing.JCheckBox();
        jLabel49 = new widget.Label();
        ketProtesha = new widget.TextBox();
        OPHasil6 = new javax.swing.JCheckBox();
        jLabel51 = new widget.Label();
        ketOrtesha = new widget.TextBox();
        OPHasil7 = new javax.swing.JCheckBox();
        jLabel52 = new widget.Label();
        TglMeninggal = new widget.Tanggal();
        jLabel53 = new widget.Label();
        OPSembuh1 = new javax.swing.JCheckBox();
        jLabel54 = new widget.Label();
        KetSembuh = new widget.TextBox();
        OPSembuh2 = new javax.swing.JCheckBox();
        jLabel55 = new widget.Label();
        KetSembuh1 = new widget.TextBox();
        OPSembuh3 = new javax.swing.JCheckBox();
        jLabel56 = new widget.Label();
        jLabel57 = new widget.Label();
        TglPengobatan1 = new widget.Tanggal();
        TglPengobatan2 = new widget.Tanggal();
        jLabel58 = new widget.Label();
        jLabel59 = new widget.Label();
        jLabel60 = new widget.Label();
        Tglistirahat = new widget.Tanggal();
        Tglistirahat2 = new widget.Tanggal();
        jLabel61 = new widget.Label();
        scrollPane17 = new widget.ScrollPane();
        KetLain = new widget.TextArea();
        Kompli1 = new javax.swing.JRadioButton();
        Kompli2 = new javax.swing.JRadioButton();
        JenisDokter = new widget.ComboBox();
        BtnPeriksaFisik = new widget.Button();
        BtnPeriksaFisik1 = new widget.Button();
        BtnPeriksaFisik2 = new widget.Button();
        OPLamaPengobatan = new javax.swing.JCheckBox();
        OPLamaIstirahat = new javax.swing.JCheckBox();
        BtnPeriksaFisik3 = new widget.Button();
        BtnPeriksaFisik4 = new widget.Button();
        internalFrame3 = new widget.InternalFrame();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();

        LoadHTML.setBorder(null);
        LoadHTML.setName("LoadHTML"); // NOI18N

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N

        MnCetakSuket.setBackground(new java.awt.Color(255, 255, 254));
        MnCetakSuket.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnCetakSuket.setForeground(new java.awt.Color(50, 50, 50));
        MnCetakSuket.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnCetakSuket.setText("Print Suket Kasus Kecelakaan Kerja BPJS TK");
        MnCetakSuket.setName("MnCetakSuket"); // NOI18N
        MnCetakSuket.setPreferredSize(new java.awt.Dimension(220, 26));
        MnCetakSuket.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnCetakSuketActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnCetakSuket);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Surat Keterangan Kecelakaan Kerja BPJS TK ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 54));
        panelGlass8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        BtnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/save-16x16.png"))); // NOI18N
        BtnSimpan.setMnemonic('S');
        BtnSimpan.setText("Simpan");
        BtnSimpan.setToolTipText("Alt+S");
        BtnSimpan.setName("BtnSimpan"); // NOI18N
        BtnSimpan.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSimpanActionPerformed(evt);
            }
        });
        BtnSimpan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnSimpanKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnSimpan);

        BtnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/stop_f2.png"))); // NOI18N
        BtnHapus.setMnemonic('H');
        BtnHapus.setText("Hapus");
        BtnHapus.setToolTipText("Alt+H");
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
        panelGlass8.add(BtnHapus);

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Ganti");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(100, 30));
        BtnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditActionPerformed(evt);
            }
        });
        BtnEdit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnEditKeyPressed(evt);
            }
        });
        panelGlass8.add(BtnEdit);

        BtnAll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Search-16x16.png"))); // NOI18N
        BtnAll.setMnemonic('M');
        BtnAll.setText("Semua");
        BtnAll.setToolTipText("Alt+M");
        BtnAll.setName("BtnAll"); // NOI18N
        BtnAll.setPreferredSize(new java.awt.Dimension(100, 30));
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
        panelGlass8.add(BtnAll);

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
        panelGlass8.add(BtnKeluar);

        internalFrame1.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        TabRawat.setBackground(new java.awt.Color(254, 255, 254));
        TabRawat.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat.setName("TabRawat"); // NOI18N
        TabRawat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawatMouseClicked(evt);
            }
        });

        internalFrame2.setBorder(null);
        internalFrame2.setName("internalFrame2"); // NOI18N
        internalFrame2.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 557));

        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(870, 1100));
        FormInput.setLayout(null);

        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(74, 10, 131, 23);

        TPasien.setEditable(false);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        FormInput.add(TPasien);
        TPasien.setBounds(309, 10, 260, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        FormInput.add(TNoRM);
        TNoRM.setBounds(207, 10, 100, 23);

        label14.setText("Dokter :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(0, 40, 70, 23);

        KdDokter.setEditable(false);
        KdDokter.setName("KdDokter"); // NOI18N
        KdDokter.setPreferredSize(new java.awt.Dimension(80, 23));
        KdDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KdDokterKeyPressed(evt);
            }
        });
        FormInput.add(KdDokter);
        KdDokter.setBounds(74, 40, 90, 23);

        NmDokter.setEditable(false);
        NmDokter.setName("NmDokter"); // NOI18N
        NmDokter.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmDokter);
        NmDokter.setBounds(166, 40, 180, 23);

        BtnDokter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter.setMnemonic('2');
        BtnDokter.setToolTipText("Alt+2");
        BtnDokter.setName("BtnDokter"); // NOI18N
        BtnDokter.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokterActionPerformed(evt);
            }
        });
        BtnDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnDokterKeyPressed(evt);
            }
        });
        FormInput.add(BtnDokter);
        BtnDokter.setBounds(348, 40, 28, 23);

        jLabel8.setText("Tgl.Lahir :");
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(580, 10, 60, 23);

        TglLahir.setEditable(false);
        TglLahir.setHighlighter(null);
        TglLahir.setName("TglLahir"); // NOI18N
        FormInput.add(TglLahir);
        TglLahir.setBounds(644, 10, 80, 23);

        Jk.setEditable(false);
        Jk.setHighlighter(null);
        Jk.setName("Jk"); // NOI18N
        FormInput.add(Jk);
        Jk.setBounds(774, 10, 80, 23);

        jLabel10.setText("No.Rawat :");
        jLabel10.setName("jLabel10"); // NOI18N
        FormInput.add(jLabel10);
        jLabel10.setBounds(0, 10, 70, 23);

        jLabel11.setText("J.K. :");
        jLabel11.setName("jLabel11"); // NOI18N
        FormInput.add(jLabel11);
        jLabel11.setBounds(740, 10, 30, 23);

        jLabel37.setText("Nomer Peserta :");
        jLabel37.setName("jLabel37"); // NOI18N
        FormInput.add(jLabel37);
        jLabel37.setBounds(10, 80, 120, 23);

        NoPeserta.setFocusTraversalPolicyProvider(true);
        NoPeserta.setName("NoPeserta"); // NOI18N
        NoPeserta.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NoPesertaKeyPressed(evt);
            }
        });
        FormInput.add(NoPeserta);
        NoPeserta.setBounds(140, 80, 280, 23);

        jSeparator1.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator1.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator1.setName("jSeparator1"); // NOI18N
        FormInput.add(jSeparator1);
        jSeparator1.setBounds(0, 70, 880, 1);

        jLabel33.setText("Nama Pemberi Kerja :");
        jLabel33.setName("jLabel33"); // NOI18N
        FormInput.add(jLabel33);
        jLabel33.setBounds(10, 120, 120, 23);

        label11.setText("Tanggal Periksa :");
        label11.setName("label11"); // NOI18N
        label11.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label11);
        label11.setBounds(640, 40, 90, 23);

        TglAsuhan.setForeground(new java.awt.Color(50, 70, 50));
        TglAsuhan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-05-2025" }));
        TglAsuhan.setDisplayFormat("dd-MM-yyyy");
        TglAsuhan.setName("TglAsuhan"); // NOI18N
        TglAsuhan.setOpaque(false);
        TglAsuhan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglAsuhanKeyPressed(evt);
            }
        });
        FormInput.add(TglAsuhan);
        TglAsuhan.setBounds(746, 40, 100, 23);

        jLabel38.setText("NIK No.Pasport (WNI/PMI) :");
        jLabel38.setName("jLabel38"); // NOI18N
        FormInput.add(jLabel38);
        jLabel38.setBounds(400, 80, 180, 23);

        NIK.setFocusTraversalPolicyProvider(true);
        NIK.setName("NIK"); // NOI18N
        NIK.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                NIKKeyPressed(evt);
            }
        });
        FormInput.add(NIK);
        NIK.setBounds(590, 80, 270, 23);

        label12.setText("Tanggal Kecelakaan :");
        label12.setName("label12"); // NOI18N
        label12.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label12);
        label12.setBounds(460, 120, 120, 23);

        TglKecelakaan.setForeground(new java.awt.Color(50, 70, 50));
        TglKecelakaan.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "09-05-2025" }));
        TglKecelakaan.setDate(new java.util.Date(1746761869000L));
        TglKecelakaan.setDisplayFormat("dd-MM-yyyy");
        TglKecelakaan.setName("TglKecelakaan"); // NOI18N
        TglKecelakaan.setOpaque(false);
        TglKecelakaan.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglKecelakaanKeyPressed(evt);
            }
        });
        FormInput.add(TglKecelakaan);
        TglKecelakaan.setBounds(590, 120, 140, 23);

        PemberiKerja.setFocusTraversalPolicyProvider(true);
        PemberiKerja.setName("PemberiKerja"); // NOI18N
        PemberiKerja.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PemberiKerjaKeyPressed(evt);
            }
        });
        FormInput.add(PemberiKerja);
        PemberiKerja.setBounds(140, 120, 280, 24);

        jLabel34.setText("Anamnesa :");
        jLabel34.setName("jLabel34"); // NOI18N
        FormInput.add(jLabel34);
        jLabel34.setBounds(10, 180, 120, 20);

        scrollPane14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane14.setName("scrollPane14"); // NOI18N

        Anamnesa.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Anamnesa.setColumns(20);
        Anamnesa.setRows(5);
        Anamnesa.setName("Anamnesa"); // NOI18N
        Anamnesa.setPreferredSize(new java.awt.Dimension(182, 92));
        Anamnesa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AnamnesaKeyPressed(evt);
            }
        });
        scrollPane14.setViewportView(Anamnesa);

        FormInput.add(scrollPane14);
        scrollPane14.setBounds(144, 159, 610, 74);

        jLabel35.setText("Pemeriksaan Fisik :");
        jLabel35.setName("jLabel35"); // NOI18N
        FormInput.add(jLabel35);
        jLabel35.setBounds(10, 280, 120, 40);

        scrollPane15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane15.setName("scrollPane15"); // NOI18N

        PemriksaanFisik.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        PemriksaanFisik.setColumns(20);
        PemriksaanFisik.setRows(5);
        PemriksaanFisik.setName("PemriksaanFisik"); // NOI18N
        PemriksaanFisik.setPreferredSize(new java.awt.Dimension(182, 92));
        PemriksaanFisik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PemriksaanFisikKeyPressed(evt);
            }
        });
        scrollPane15.setViewportView(PemriksaanFisik);

        FormInput.add(scrollPane15);
        scrollPane15.setBounds(144, 249, 610, 110);

        jLabel36.setText("Tindakan Medis :");
        jLabel36.setName("jLabel36"); // NOI18N
        FormInput.add(jLabel36);
        jLabel36.setBounds(10, 410, 120, 20);

        scrollPane16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane16.setName("scrollPane16"); // NOI18N

        Tatalaksana.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Tatalaksana.setColumns(20);
        Tatalaksana.setRows(5);
        Tatalaksana.setName("Tatalaksana"); // NOI18N
        Tatalaksana.setPreferredSize(new java.awt.Dimension(182, 92));
        Tatalaksana.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TatalaksanaKeyPressed(evt);
            }
        });
        scrollPane16.setViewportView(Tatalaksana);

        FormInput.add(scrollPane16);
        scrollPane16.setBounds(144, 369, 610, 100);

        jLabel39.setText("Diagnosis :");
        jLabel39.setName("jLabel39"); // NOI18N
        FormInput.add(jLabel39);
        jLabel39.setBounds(20, 490, 110, 23);

        KetKomplikasi.setEditable(false);
        KetKomplikasi.setEnabled(false);
        KetKomplikasi.setFocusTraversalPolicyProvider(true);
        KetKomplikasi.setName("KetKomplikasi"); // NOI18N
        KetKomplikasi.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetKomplikasiKeyPressed(evt);
            }
        });
        FormInput.add(KetKomplikasi);
        KetKomplikasi.setBounds(490, 540, 270, 24);

        jLabel40.setText("Komorbitas / Komplikasi :");
        jLabel40.setName("jLabel40"); // NOI18N
        FormInput.add(jLabel40);
        jLabel40.setBounds(10, 540, 170, 20);

        Diagnosa.setFocusTraversalPolicyProvider(true);
        Diagnosa.setName("Diagnosa"); // NOI18N
        Diagnosa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaKeyPressed(evt);
            }
        });
        FormInput.add(Diagnosa);
        Diagnosa.setBounds(140, 490, 620, 24);

        jLabel43.setText("Hasil Pemeriksaan / Pengobatan :");
        jLabel43.setName("jLabel43"); // NOI18N
        FormInput.add(jLabel43);
        jLabel43.setBounds(10, 580, 170, 20);

        OPHasil1.setName("OPHasil1"); // NOI18N
        OPHasil1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPHasil1ActionPerformed(evt);
            }
        });
        FormInput.add(OPHasil1);
        OPHasil1.setBounds(210, 580, 20, 20);

        jLabel44.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel44.setText("Sembuh tanpa cacat");
        jLabel44.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel44.setName("jLabel44"); // NOI18N
        FormInput.add(jLabel44);
        jLabel44.setBounds(240, 580, 220, 20);

        OPHasil2.setName("OPHasil2"); // NOI18N
        OPHasil2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPHasil2ActionPerformed(evt);
            }
        });
        FormInput.add(OPHasil2);
        OPHasil2.setBounds(210, 610, 20, 20);

        jLabel45.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel45.setText("Cacat anatomi akibat kehilangan anggota badan");
        jLabel45.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel45.setName("jLabel45"); // NOI18N
        FormInput.add(jLabel45);
        jLabel45.setBounds(240, 610, 290, 20);

        OPHasil3.setName("OPHasil3"); // NOI18N
        OPHasil3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPHasil3ActionPerformed(evt);
            }
        });
        FormInput.add(OPHasil3);
        OPHasil3.setBounds(210, 640, 20, 20);

        jLabel46.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel46.setText("% terbilang");
        jLabel46.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel46.setName("jLabel46"); // NOI18N
        FormInput.add(jLabel46);
        jLabel46.setBounds(530, 670, 80, 20);

        KetCacat.setEditable(false);
        KetCacat.setBackground(new java.awt.Color(255, 51, 51));
        KetCacat.setFocusTraversalPolicyProvider(true);
        KetCacat.setName("KetCacat"); // NOI18N
        KetCacat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetCacatKeyPressed(evt);
            }
        });
        FormInput.add(KetCacat);
        KetCacat.setBounds(510, 606, 250, 24);

        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel47.setText("Cacat fungsi pada anggota badan");
        jLabel47.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel47.setName("jLabel47"); // NOI18N
        FormInput.add(jLabel47);
        jLabel47.setBounds(240, 640, 290, 20);

        KetCacatFungsi1.setEditable(false);
        KetCacatFungsi1.setFocusTraversalPolicyProvider(true);
        KetCacatFungsi1.setName("KetCacatFungsi1"); // NOI18N
        KetCacatFungsi1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetCacatFungsi1KeyPressed(evt);
            }
        });
        FormInput.add(KetCacatFungsi1);
        KetCacatFungsi1.setBounds(510, 640, 250, 24);

        KetCacatFungsi2.setEditable(false);
        KetCacatFungsi2.setFocusTraversalPolicyProvider(true);
        KetCacatFungsi2.setName("KetCacatFungsi2"); // NOI18N
        KetCacatFungsi2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetCacatFungsi2KeyPressed(evt);
            }
        });
        FormInput.add(KetCacatFungsi2);
        KetCacatFungsi2.setBounds(420, 670, 100, 24);

        KetCacatFungsi3.setEditable(false);
        KetCacatFungsi3.setFocusTraversalPolicyProvider(true);
        KetCacatFungsi3.setName("KetCacatFungsi3"); // NOI18N
        KetCacatFungsi3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetCacatFungsi3KeyPressed(evt);
            }
        });
        FormInput.add(KetCacatFungsi3);
        KetCacatFungsi3.setBounds(600, 670, 160, 24);

        jLabel48.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel48.setText("dengan besaran cacat fungsi ");
        jLabel48.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel48.setName("jLabel48"); // NOI18N
        FormInput.add(jLabel48);
        jLabel48.setBounds(240, 670, 170, 20);

        OPHasil4.setName("OPHasil4"); // NOI18N
        OPHasil4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPHasil4ActionPerformed(evt);
            }
        });
        FormInput.add(OPHasil4);
        OPHasil4.setBounds(210, 700, 20, 20);

        jLabel49.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel49.setText("Memerlukan prothesa berupa");
        jLabel49.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel49.setName("jLabel49"); // NOI18N
        FormInput.add(jLabel49);
        jLabel49.setBounds(240, 700, 180, 20);

        ketProtesha.setEditable(false);
        ketProtesha.setFocusTraversalPolicyProvider(true);
        ketProtesha.setName("ketProtesha"); // NOI18N
        ketProtesha.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ketProteshaKeyPressed(evt);
            }
        });
        FormInput.add(ketProtesha);
        ketProtesha.setBounds(420, 700, 340, 24);

        OPHasil6.setName("OPHasil6"); // NOI18N
        OPHasil6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPHasil6ActionPerformed(evt);
            }
        });
        FormInput.add(OPHasil6);
        OPHasil6.setBounds(210, 740, 20, 21);

        jLabel51.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel51.setText("Memerlukan orthesa berupa");
        jLabel51.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel51.setName("jLabel51"); // NOI18N
        FormInput.add(jLabel51);
        jLabel51.setBounds(240, 740, 180, 20);

        ketOrtesha.setEditable(false);
        ketOrtesha.setFocusTraversalPolicyProvider(true);
        ketOrtesha.setName("ketOrtesha"); // NOI18N
        ketOrtesha.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ketOrteshaKeyPressed(evt);
            }
        });
        FormInput.add(ketOrtesha);
        ketOrtesha.setBounds(420, 740, 340, 24);

        OPHasil7.setName("OPHasil7"); // NOI18N
        OPHasil7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPHasil7ActionPerformed(evt);
            }
        });
        FormInput.add(OPHasil7);
        OPHasil7.setBounds(210, 770, 20, 20);

        jLabel52.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel52.setText("Meninggal dunia tanggal  dan jam ");
        jLabel52.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel52.setName("jLabel52"); // NOI18N
        FormInput.add(jLabel52);
        jLabel52.setBounds(240, 770, 200, 20);

        TglMeninggal.setEditable(false);
        TglMeninggal.setForeground(new java.awt.Color(50, 70, 50));
        TglMeninggal.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-05-2025 13:33:02" }));
        TglMeninggal.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglMeninggal.setEnabled(false);
        TglMeninggal.setName("TglMeninggal"); // NOI18N
        TglMeninggal.setOpaque(false);
        TglMeninggal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglMeninggalKeyPressed(evt);
            }
        });
        FormInput.add(TglMeninggal);
        TglMeninggal.setBounds(450, 770, 300, 20);

        jLabel53.setText("Setelah sembuh peserta  dapat melakukan pekerjaan :");
        jLabel53.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel53.setDoubleBuffered(true);
        jLabel53.setName("jLabel53"); // NOI18N
        FormInput.add(jLabel53);
        jLabel53.setBounds(10, 830, 170, 14);

        OPSembuh1.setName("OPSembuh1"); // NOI18N
        OPSembuh1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPSembuh1ActionPerformed(evt);
            }
        });
        FormInput.add(OPSembuh1);
        OPSembuh1.setBounds(210, 830, 20, 21);

        jLabel54.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel54.setText("Biasa dengan kondisi tertentu berupa");
        jLabel54.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel54.setName("jLabel54"); // NOI18N
        FormInput.add(jLabel54);
        jLabel54.setBounds(240, 830, 220, 20);

        KetSembuh.setEditable(false);
        KetSembuh.setFocusTraversalPolicyProvider(true);
        KetSembuh.setName("KetSembuh"); // NOI18N
        KetSembuh.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetSembuhKeyPressed(evt);
            }
        });
        FormInput.add(KetSembuh);
        KetSembuh.setBounds(460, 830, 300, 24);

        OPSembuh2.setName("OPSembuh2"); // NOI18N
        OPSembuh2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPSembuh2ActionPerformed(evt);
            }
        });
        FormInput.add(OPSembuh2);
        OPSembuh2.setBounds(210, 860, 20, 20);

        jLabel55.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel55.setText("Ringan dengan kondisi tertentu berupa");
        jLabel55.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel55.setName("jLabel55"); // NOI18N
        FormInput.add(jLabel55);
        jLabel55.setBounds(240, 860, 220, 20);

        KetSembuh1.setEditable(false);
        KetSembuh1.setFocusTraversalPolicyProvider(true);
        KetSembuh1.setName("KetSembuh1"); // NOI18N
        KetSembuh1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetSembuh1KeyPressed(evt);
            }
        });
        FormInput.add(KetSembuh1);
        KetSembuh1.setBounds(460, 860, 300, 24);

        OPSembuh3.setName("OPSembuh3"); // NOI18N
        OPSembuh3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPSembuh3ActionPerformed(evt);
            }
        });
        FormInput.add(OPSembuh3);
        OPSembuh3.setBounds(210, 890, 20, 20);

        jLabel56.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel56.setText("s/d");
        jLabel56.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel56.setName("jLabel56"); // NOI18N
        FormInput.add(jLabel56);
        jLabel56.setBounds(390, 930, 30, 20);

        jLabel57.setText("Lama Pengobatan / Perawatan :");
        jLabel57.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel57.setDoubleBuffered(true);
        jLabel57.setName("jLabel57"); // NOI18N
        FormInput.add(jLabel57);
        jLabel57.setBounds(10, 930, 170, 20);

        TglPengobatan1.setEditable(false);
        TglPengobatan1.setForeground(new java.awt.Color(50, 70, 50));
        TglPengobatan1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "09-05-2025" }));
        TglPengobatan1.setDate(new java.util.Date(1746769910000L));
        TglPengobatan1.setDisplayFormat("dd-MM-yyyy");
        TglPengobatan1.setEnabled(false);
        TglPengobatan1.setName("TglPengobatan1"); // NOI18N
        TglPengobatan1.setOpaque(false);
        TglPengobatan1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglPengobatan1KeyPressed(evt);
            }
        });
        FormInput.add(TglPengobatan1);
        TglPengobatan1.setBounds(210, 930, 160, 20);

        TglPengobatan2.setEditable(false);
        TglPengobatan2.setForeground(new java.awt.Color(50, 70, 50));
        TglPengobatan2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-05-2025" }));
        TglPengobatan2.setDisplayFormat("dd-MM-yyyy");
        TglPengobatan2.setEnabled(false);
        TglPengobatan2.setName("TglPengobatan2"); // NOI18N
        TglPengobatan2.setOpaque(false);
        TglPengobatan2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglPengobatan2KeyPressed(evt);
            }
        });
        FormInput.add(TglPengobatan2);
        TglPengobatan2.setBounds(440, 930, 160, 20);

        jLabel58.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel58.setText("Tidak dapat bekerja");
        jLabel58.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel58.setName("jLabel58"); // NOI18N
        FormInput.add(jLabel58);
        jLabel58.setBounds(240, 890, 220, 20);

        jLabel59.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel59.setText("s/d");
        jLabel59.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel59.setName("jLabel59"); // NOI18N
        FormInput.add(jLabel59);
        jLabel59.setBounds(390, 960, 30, 14);

        jLabel60.setText("Diberikan istirahat :");
        jLabel60.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel60.setDoubleBuffered(true);
        jLabel60.setName("jLabel60"); // NOI18N
        FormInput.add(jLabel60);
        jLabel60.setBounds(10, 960, 170, 14);

        Tglistirahat.setEditable(false);
        Tglistirahat.setForeground(new java.awt.Color(50, 70, 50));
        Tglistirahat.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-05-2025" }));
        Tglistirahat.setDisplayFormat("dd-MM-yyyy");
        Tglistirahat.setEnabled(false);
        Tglistirahat.setName("Tglistirahat"); // NOI18N
        Tglistirahat.setOpaque(false);
        Tglistirahat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglistirahatKeyPressed(evt);
            }
        });
        FormInput.add(Tglistirahat);
        Tglistirahat.setBounds(210, 960, 160, 20);

        Tglistirahat2.setEditable(false);
        Tglistirahat2.setForeground(new java.awt.Color(50, 70, 50));
        Tglistirahat2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-05-2025" }));
        Tglistirahat2.setDisplayFormat("dd-MM-yyyy");
        Tglistirahat2.setEnabled(false);
        Tglistirahat2.setName("Tglistirahat2"); // NOI18N
        Tglistirahat2.setOpaque(false);
        Tglistirahat2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Tglistirahat2KeyPressed(evt);
            }
        });
        FormInput.add(Tglistirahat2);
        Tglistirahat2.setBounds(440, 960, 160, 20);

        jLabel61.setText("Keteranga lainya jika perlu :");
        jLabel61.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel61.setDoubleBuffered(true);
        jLabel61.setName("jLabel61"); // NOI18N
        FormInput.add(jLabel61);
        jLabel61.setBounds(10, 1000, 170, 20);

        scrollPane17.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane17.setName("scrollPane17"); // NOI18N

        KetLain.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        KetLain.setColumns(20);
        KetLain.setRows(5);
        KetLain.setName("KetLain"); // NOI18N
        KetLain.setPreferredSize(new java.awt.Dimension(182, 92));
        KetLain.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KetLainKeyPressed(evt);
            }
        });
        scrollPane17.setViewportView(KetLain);

        FormInput.add(scrollPane17);
        scrollPane17.setBounds(214, 989, 540, 60);

        buttonGroup1.add(Kompli1);
        Kompli1.setSelected(true);
        Kompli1.setText("Tidak Ada");
        Kompli1.setToolTipText("");
        Kompli1.setName("Kompli1"); // NOI18N
        Kompli1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Kompli1ActionPerformed(evt);
            }
        });
        FormInput.add(Kompli1);
        Kompli1.setBounds(210, 540, 120, 23);

        buttonGroup1.add(Kompli2);
        Kompli2.setText("Ada, Sebutkan");
        Kompli2.setToolTipText("");
        Kompli2.setName("Kompli2"); // NOI18N
        Kompli2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Kompli2ActionPerformed(evt);
            }
        });
        FormInput.add(Kompli2);
        Kompli2.setBounds(350, 540, 130, 23);

        JenisDokter.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "-", "Dokter Pemeriksa", "Dokter Penasehat" }));
        JenisDokter.setName("JenisDokter"); // NOI18N
        JenisDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                JenisDokterKeyPressed(evt);
            }
        });
        FormInput.add(JenisDokter);
        JenisDokter.setBounds(450, 40, 140, 23);

        BtnPeriksaFisik.setBackground(new java.awt.Color(204, 204, 204));
        BtnPeriksaFisik.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPeriksaFisik.setMnemonic('2');
        BtnPeriksaFisik.setText("Triase Primer");
        BtnPeriksaFisik.setToolTipText("Alt+2");
        BtnPeriksaFisik.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnPeriksaFisik.setName("BtnPeriksaFisik"); // NOI18N
        BtnPeriksaFisik.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPeriksaFisik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPeriksaFisikActionPerformed(evt);
            }
        });
        FormInput.add(BtnPeriksaFisik);
        BtnPeriksaFisik.setBounds(760, 150, 140, 23);

        BtnPeriksaFisik1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPeriksaFisik1.setMnemonic('2');
        BtnPeriksaFisik1.setText("Triase Sekunder");
        BtnPeriksaFisik1.setToolTipText("Alt+2");
        BtnPeriksaFisik1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnPeriksaFisik1.setName("BtnPeriksaFisik1"); // NOI18N
        BtnPeriksaFisik1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPeriksaFisik1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPeriksaFisik1ActionPerformed(evt);
            }
        });
        FormInput.add(BtnPeriksaFisik1);
        BtnPeriksaFisik1.setBounds(760, 180, 150, 23);

        BtnPeriksaFisik2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPeriksaFisik2.setMnemonic('2');
        BtnPeriksaFisik2.setText("TTV Triase");
        BtnPeriksaFisik2.setToolTipText("Alt+2");
        BtnPeriksaFisik2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnPeriksaFisik2.setName("BtnPeriksaFisik2"); // NOI18N
        BtnPeriksaFisik2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPeriksaFisik2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPeriksaFisik2ActionPerformed(evt);
            }
        });
        FormInput.add(BtnPeriksaFisik2);
        BtnPeriksaFisik2.setBounds(760, 260, 160, 23);

        OPLamaPengobatan.setName("OPLamaPengobatan"); // NOI18N
        OPLamaPengobatan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPLamaPengobatanActionPerformed(evt);
            }
        });
        FormInput.add(OPLamaPengobatan);
        OPLamaPengobatan.setBounds(610, 930, 20, 20);

        OPLamaIstirahat.setName("OPLamaIstirahat"); // NOI18N
        OPLamaIstirahat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OPLamaIstirahatActionPerformed(evt);
            }
        });
        FormInput.add(OPLamaIstirahat);
        OPLamaIstirahat.setBounds(610, 960, 20, 20);

        BtnPeriksaFisik3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPeriksaFisik3.setMnemonic('2');
        BtnPeriksaFisik3.setText("SUBJEK SOAP");
        BtnPeriksaFisik3.setToolTipText("Alt+2");
        BtnPeriksaFisik3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnPeriksaFisik3.setName("BtnPeriksaFisik3"); // NOI18N
        BtnPeriksaFisik3.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPeriksaFisik3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPeriksaFisik3ActionPerformed(evt);
            }
        });
        FormInput.add(BtnPeriksaFisik3);
        BtnPeriksaFisik3.setBounds(760, 210, 150, 23);

        BtnPeriksaFisik4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPeriksaFisik4.setMnemonic('2');
        BtnPeriksaFisik4.setText("TTV Keperawatan Ralan");
        BtnPeriksaFisik4.setToolTipText("Alt+2");
        BtnPeriksaFisik4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnPeriksaFisik4.setName("BtnPeriksaFisik4"); // NOI18N
        BtnPeriksaFisik4.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPeriksaFisik4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPeriksaFisik4ActionPerformed(evt);
            }
        });
        FormInput.add(BtnPeriksaFisik4);
        BtnPeriksaFisik4.setBounds(760, 290, 230, 23);

        scrollInput.setViewportView(FormInput);

        internalFrame2.add(scrollInput, java.awt.BorderLayout.CENTER);

        TabRawat.addTab("Input Penilaian", internalFrame2);

        internalFrame3.setBorder(null);
        internalFrame3.setName("internalFrame3"); // NOI18N
        internalFrame3.setLayout(new java.awt.BorderLayout(1, 1));

        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat.setComponentPopupMenu(jPopupMenu1);
        tbObat.setName("tbObat"); // NOI18N
        tbObat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObatMouseClicked(evt);
            }
        });
        tbObat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObatKeyPressed(evt);
            }
        });
        Scroll.setViewportView(tbObat);

        internalFrame3.add(Scroll, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tgl .Pemeriksaan :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(100, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-05-2025" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "23-05-2025" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(195, 23));
        TCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TCariKeyPressed(evt);
            }
        });
        panelGlass9.add(TCari);

        BtnCari.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/accept.png"))); // NOI18N
        BtnCari.setMnemonic('3');
        BtnCari.setToolTipText("Alt+3");
        BtnCari.setName("BtnCari"); // NOI18N
        BtnCari.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCariActionPerformed(evt);
            }
        });
        BtnCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnCariKeyPressed(evt);
            }
        });
        panelGlass9.add(BtnCari);

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(60, 23));
        panelGlass9.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass9.add(LCount);

        internalFrame3.add(panelGlass9, java.awt.BorderLayout.PAGE_END);

        TabRawat.addTab("Data Penilaian", internalFrame3);

        internalFrame1.add(TabRawat, java.awt.BorderLayout.CENTER);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            isRawat();
        }else{            
            Valid.pindah(evt,TCari,BtnDokter);
        }
}//GEN-LAST:event_TNoRwKeyPressed
    private void checksimpan(){
        if(Kompli1.isSelected()==true){
           komplikasi = "tidak";
           ket_komplikasi = "";
        }else if(Kompli2.isSelected()==true){
           komplikasi = "ya";
           ket_komplikasi = KetKomplikasi.getText();
        }
        
        if(OPHasil1.isSelected()==true){
            hasil_tanpa_cacat = "ya";
        }else{
            hasil_tanpa_cacat = "tidak";
        }
        
        if(OPHasil2.isSelected()==true){
            hasil_cacat_anatomi = "ya";
            ket_cacat_anatiomi = KetCacat.getText();
        }else{
            hasil_cacat_anatomi = "tidak";
            ket_cacat_anatiomi = "";
        }
        
        if(OPHasil3.isSelected()==true){
            hasil_cacat_fungsi = "ya";
            ket_hasil_cacat_fungsi_1 = KetCacatFungsi1.getText();
            ket_hasil_cacat_fungsi_2 = KetCacatFungsi2.getText();
            ket_hasil_cacat_fungsi_3 = KetCacatFungsi3.getText();
        }else{
            hasil_cacat_fungsi = "tidak";
            ket_hasil_cacat_fungsi_1 = "";
            ket_hasil_cacat_fungsi_2 = "";
            ket_hasil_cacat_fungsi_3 = "";
        }
        
        if(OPHasil4.isSelected()==true){
            prothesa = "ya";
            ket_prothesa = ketProtesha.getText();
        }else{
            prothesa = "tidak";
            ket_prothesa = "";
        }
        
        if(OPHasil6.isSelected()==true){
            orthesa = "ya";
            ket_orthesa = ketOrtesha.getText();
        }else{
            orthesa = "tidak";
            ket_orthesa = "";
        }
        
        if(OPHasil7.isSelected()==true){
            tgl_meninggal = Valid.SetTgl(TglMeninggal.getSelectedItem()+"");
            jam_meninggal = TglMeninggal.getSelectedItem().toString().substring(11,19);
        }else{
            tgl_meninggal = "0001-01-01";
            jam_meninggal = "00:00:00";
        }
        
        if(OPSembuh1.isSelected()==true){
           sembuh_biasa = "ya";
           ket_sembuh_biasa = KetSembuh.getText();
        }else{
           sembuh_biasa = "tidak";
           ket_sembuh_biasa = "";
        }
        
        if(OPSembuh2.isSelected()==true){
           sembuh_ringan = "ya";
           ket_sembuh_ringan = KetSembuh1.getText();
        }else{
           sembuh_ringan = "tidak";
           ket_sembuh_ringan = "";
        }
        
        if(OPSembuh3.isSelected()==true){
           tidak_bekerja = "ya";
        }else{
           tidak_bekerja = "tidak";
        }
        
        if(OPLamaPengobatan.isSelected()==true){
            tgl_prw1 = Valid.SetTgl(TglPengobatan1.getSelectedItem()+"");
            tgl_prw2 = Valid.SetTgl(TglPengobatan2.getSelectedItem()+"");
        }else{
            tgl_prw1 = "0001-01-01";
            tgl_prw2 = "0001-01-01";
        }
        
        if(OPLamaIstirahat.isSelected()==true){
            tgl_rehat1 = Valid.SetTgl(Tglistirahat.getSelectedItem()+"");
            tgl_rehat2 = Valid.SetTgl(Tglistirahat2.getSelectedItem()+"");
        }else{
            tgl_rehat1 = "0001-01-01";
            tgl_rehat2 = "0001-01-01";
        }
    }
    
    private void simpan(){
        checksimpan();
        if(Sequel.menyimpantf("suketkk_bpjstk_customrsms","?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",37,new String[]{
                TNoRw.getText(),
                NoPeserta.getText(),
                NIK.getText(),
                PemberiKerja.getText(),
                Valid.SetTgl(TglKecelakaan.getSelectedItem()+""),
                Valid.SetTgl(TglAsuhan.getSelectedItem()+""),
                Anamnesa.getText(),
                PemriksaanFisik.getText(),
                Tatalaksana.getText(),
                Diagnosa.getText(),
                komplikasi,
                ket_komplikasi,
                hasil_tanpa_cacat,
                hasil_cacat_anatomi,
                ket_cacat_anatiomi,
                hasil_cacat_fungsi,
                ket_hasil_cacat_fungsi_1,
                ket_hasil_cacat_fungsi_2,
                ket_hasil_cacat_fungsi_3,
                prothesa,
                ket_prothesa,
                orthesa,
                ket_orthesa,
                tgl_meninggal,
                jam_meninggal,
                sembuh_biasa,
                ket_sembuh_biasa,
                sembuh_ringan,
                ket_sembuh_ringan,
                tidak_bekerja,
                tgl_prw1,
                tgl_prw2,
                tgl_rehat1,
                tgl_rehat2,
                KetLain.getText(),
                KdDokter.getText(),
                JenisDokter.getSelectedItem().toString()
            })==true){
                emptTeks();
                TabRawat.setSelectedIndex(1);
                tampil();
        }
    }
    
    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
        }else if(JenisDokter.getSelectedItem().toString().equals("-")){
            Valid.textKosong(JenisDokter,"Jenis Dokter");
        }else if(Anamnesa.getText().trim().equals("")){
            Valid.textKosong(Anamnesa,"Anamnesa");
        }else if(PemriksaanFisik.getText().trim().equals("")){
            Valid.textKosong(PemriksaanFisik,"Pemeriksaan Fisik");
        }else if(Tatalaksana.getText().trim().equals("")){
            Valid.textKosong(Tatalaksana,"Tindakan Medis");
        }else if(Diagnosa.getText().trim().equals("")){
            Valid.textKosong(Diagnosa,"Diagnosa");
        }else if (Kompli2.isSelected() == true && KetKomplikasi.getText().trim().equals("")) {
            Valid.textKosong(KetKomplikasi, "Keterangan Komplikasi");
        }else if (OPHasil2.isSelected() == true && KetCacat.getText().trim().equals("")) {
            Valid.textKosong(KetCacat, "Keterangan Cacat");
        }else if (OPHasil3.isSelected() == true && KetCacatFungsi1.getText().trim().equals("")) {
            Valid.textKosong(KetCacatFungsi1, "Keterangan Cacat Fungsi 1");
        }else if (OPHasil3.isSelected() == true && KetCacatFungsi2.getText().trim().equals("")) {
            Valid.textKosong(KetCacatFungsi2, "Keterangan Cacat Fungsi 2");
        }else if (OPHasil3.isSelected() == true && KetCacatFungsi3.getText().trim().equals("")) {
            Valid.textKosong(KetCacatFungsi3, "Keterangan Cacat Fungsi 3");
        }else if (OPHasil4.isSelected() == true && ketProtesha.getText().trim().equals("")) {
            Valid.textKosong(ketProtesha, "Keterangan Protesha");
        }else if (OPHasil6.isSelected() == true && ketOrtesha.getText().trim().equals("")) {
            Valid.textKosong(ketOrtesha, "Keterangan Ortesha");
        }else if (OPSembuh1.isSelected() == true && KetSembuh.getText().trim().equals("")) {
            Valid.textKosong(KetSembuh, "Keterangan Ket Sembuh Biasa");
        }else if (OPSembuh2.isSelected() == true && KetSembuh1.getText().trim().equals("")) {
            Valid.textKosong(KetSembuh1, "Keterangan Ket Sembuh Ringan");
        }else if (OPHasil1.isSelected() == false && OPHasil2.isSelected() == false && OPHasil3.isSelected() == false && OPHasil4.isSelected() == false && OPHasil6.isSelected() == false && OPHasil7.isSelected() == false) {
            JOptionPane.showMessageDialog(null,"Hasil pemeriksaan belum ada yang dipilih");
        }else if (OPSembuh1.isSelected() == false && OPSembuh2.isSelected() == false && OPSembuh3.isSelected() == false) {
            JOptionPane.showMessageDialog(null,"Setelah sembuh belum ada yang dipilih");
        }else if (OPLamaPengobatan.isSelected() == false && OPLamaIstirahat.isSelected() == false) {
            JOptionPane.showMessageDialog(null,"Lama Pengobatan / Istirahat belum diisi");
        }else{
            simpan();
        }
    
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(tbObat.getSelectedRow()>-1){
            if(akses.getkode().equals("Admin Utama")){
                i = JOptionPane.showConfirmDialog(rootPane,"Yakin data mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
                if (i == JOptionPane.YES_OPTION) {
                   hapus();
                }
            }else{
                if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),39).toString())){
                    i = JOptionPane.showConfirmDialog(rootPane,"Yakin data mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
                    if (i == JOptionPane.YES_OPTION) {
                       hapus();
                    }
                }else{
                    JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh dokter yang bersangkutan..!!");
                }
            }
        }else{
            JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
        }              
            
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if(NmDokter.getText().trim().equals("")){
            Valid.textKosong(BtnDokter,"Dokter");
        }else if(JenisDokter.getSelectedItem().toString().equals("-")){
            Valid.textKosong(JenisDokter,"Jenis Dokter");
        }else if(Anamnesa.getText().trim().equals("")){
            Valid.textKosong(Anamnesa,"Anamnesa");
        }else if(PemriksaanFisik.getText().trim().equals("")){
            Valid.textKosong(PemriksaanFisik,"Pemeriksaan Fisik");
        }else if(Tatalaksana.getText().trim().equals("")){
            Valid.textKosong(Tatalaksana,"Tindakan Medis");
        }else if(Diagnosa.getText().trim().equals("")){
            Valid.textKosong(Diagnosa,"Diagnosa");
        }else if (Kompli2.isSelected() == true && KetKomplikasi.getText().trim().equals("")) {
            Valid.textKosong(KetKomplikasi, "Keterangan Komplikasi");
        }else if (OPHasil2.isSelected() == true && KetCacat.getText().trim().equals("")) {
            Valid.textKosong(KetCacat, "Keterangan Cacat");
        }else if (OPHasil3.isSelected() == true && KetCacatFungsi1.getText().trim().equals("")) {
            Valid.textKosong(KetCacatFungsi1, "Keterangan Cacat Fungsi 1");
        }else if (OPHasil3.isSelected() == true && KetCacatFungsi2.getText().trim().equals("")) {
            Valid.textKosong(KetCacatFungsi2, "Keterangan Cacat Fungsi 2");
        }else if (OPHasil3.isSelected() == true && KetCacatFungsi3.getText().trim().equals("")) {
            Valid.textKosong(KetCacatFungsi3, "Keterangan Cacat Fungsi 3");
        }else if (OPHasil4.isSelected() == true && ketProtesha.getText().trim().equals("")) {
            Valid.textKosong(ketProtesha, "Keterangan Protesha");
        }else if (OPHasil6.isSelected() == true && ketOrtesha.getText().trim().equals("")) {
            Valid.textKosong(ketOrtesha, "Keterangan Ortesha");
        }else if (OPSembuh1.isSelected() == true && KetSembuh.getText().trim().equals("")) {
            Valid.textKosong(KetSembuh, "Keterangan Ket Sembuh Biasa");
        }else if (OPSembuh2.isSelected() == true && KetSembuh1.getText().trim().equals("")) {
            Valid.textKosong(KetSembuh1, "Keterangan Ket Sembuh Ringan");
        }else if (OPHasil1.isSelected() == false && OPHasil2.isSelected() == false && OPHasil3.isSelected() == false && OPHasil4.isSelected() == false && OPHasil6.isSelected() == false && OPHasil7.isSelected() == false) {
            JOptionPane.showMessageDialog(null,"Hasil pemeriksaan belum ada yang dipilih");
        }else if (OPSembuh1.isSelected() == false && OPSembuh2.isSelected() == false && OPSembuh3.isSelected() == false) {
            JOptionPane.showMessageDialog(null,"Setelah sembuh belum ada yang dipilih");
        }else if (OPLamaPengobatan.isSelected() == false && OPLamaIstirahat.isSelected() == false) {
            JOptionPane.showMessageDialog(null,"Lama Pengobatan / Istirahat belum diisi");
        }else{
            if(tbObat.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                    ganti();
                }else{
                    if(KdDokter.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),39).toString())){
                        ganti();
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh dokter yang bersangkutan..!!");
                    }
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
            }
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnHapus, BtnAll);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnKeluarActionPerformed(null);
        }else{Valid.pindah(evt,BtnEdit,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void TCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            BtnCariActionPerformed(null);
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_DOWN){
            BtnCari.requestFocus();
        }else if(evt.getKeyCode()==KeyEvent.VK_PAGE_UP){
            BtnKeluar.requestFocus();
        }
}//GEN-LAST:event_TCariKeyPressed

    private void BtnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCariActionPerformed
        tampil();
}//GEN-LAST:event_BtnCariActionPerformed

    private void BtnCariKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnCariKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
}//GEN-LAST:event_BtnCariKeyPressed

    private void BtnAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAllActionPerformed
        TCari.setText("");
        tampil();
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            TCari.setText("");
            tampil();
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
            }
            if((evt.getClickCount()==2)&&(tbObat.getSelectedColumn()==0)){
                TabRawat.setSelectedIndex(0);
            }
        }
}//GEN-LAST:event_tbObatMouseClicked

    private void tbObatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObatKeyPressed
        if(tabMode.getRowCount()!=0){
            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
                try {
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
                try {
                    getData();
                    TabRawat.setSelectedIndex(0);
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbObatKeyPressed

    private void KdDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KdDokterKeyPressed
        
    }//GEN-LAST:event_KdDokterKeyPressed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setAlwaysOnTop(false);
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
        //Valid.pindah(evt,Monitoring,BtnSimpan);
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void NoPesertaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NoPesertaKeyPressed
       
    }//GEN-LAST:event_NoPesertaKeyPressed

    private void TabRawatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawatMouseClicked
        if(TabRawat.getSelectedIndex()==1){
            tampil();
        }
    }//GEN-LAST:event_TabRawatMouseClicked

    private void TglAsuhanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglAsuhanKeyPressed
      
    }//GEN-LAST:event_TglAsuhanKeyPressed

    private void MnCetakSuketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnCetakSuketActionPerformed
        if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());          
            param.put("logo",Sequel.cariGambar("select setting.logo from setting")); 
            param.put("logobpjstk",Sequel.cariGambar("select bpjstk from gambar"));
            param.put("lokalisbpjstk",Sequel.cariGambar("select fisik_bpjstk from gambar")); 
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            param.put("finger","Dikeluarkan di "+akses.getnamars()+", Kabupaten/Kota "+akses.getkabupatenrs()+"\nDitandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString())); 
            
            Valid.MyReportqry("rptCetakSuketBPJSTK.jasper","report","::[ Laporan Suket Kecelakaan Kerja BPJS TK ]::",
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir, "+
                        "suketkk_bpjstk_customrsms.no_peserta,suketkk_bpjstk_customrsms.nik,suketkk_bpjstk_customrsms.nm_pemberi_kerja,suketkk_bpjstk_customrsms.tgl_kecelakaan, "+
                        "suketkk_bpjstk_customrsms.tgl_pemeriksaan,suketkk_bpjstk_customrsms.anamnesa,suketkk_bpjstk_customrsms.pemeriksaan_fisik,suketkk_bpjstk_customrsms.tata_laksana, "+
                        "suketkk_bpjstk_customrsms.diagnosa,suketkk_bpjstk_customrsms.komplikasi,suketkk_bpjstk_customrsms.ket_komplikasi,suketkk_bpjstk_customrsms.hasil_tanpa_cacat, "+
                        "suketkk_bpjstk_customrsms.hasil_cacat_anatomi,suketkk_bpjstk_customrsms.ket_cacat_anatiomi,suketkk_bpjstk_customrsms.hasil_cacat_fungsi,suketkk_bpjstk_customrsms.ket_hasil_cacat_fungsi_1, "+
                        "suketkk_bpjstk_customrsms.ket_hasil_cacat_fungsi_2,suketkk_bpjstk_customrsms.ket_hasil_cacat_fungsi_3,suketkk_bpjstk_customrsms.prothesa,suketkk_bpjstk_customrsms.ket_prothesa, "+
                        "suketkk_bpjstk_customrsms.orthesa,suketkk_bpjstk_customrsms.ket_orthesa,suketkk_bpjstk_customrsms.tgl_meninggal,suketkk_bpjstk_customrsms.jam_meninggal,suketkk_bpjstk_customrsms.sembuh_biasa, "+
                        "suketkk_bpjstk_customrsms.ket_sembuh_biasa,suketkk_bpjstk_customrsms.sembuh_ringan,suketkk_bpjstk_customrsms.ket_sembuh_ringan,suketkk_bpjstk_customrsms.tidak_bekerja,suketkk_bpjstk_customrsms.tgl_awal_perawatan, "+
                        "suketkk_bpjstk_customrsms.tgl_akhir_perawatan,suketkk_bpjstk_customrsms.tgl_awal_istirahat,suketkk_bpjstk_customrsms.tgl_akhir_istirahat,suketkk_bpjstk_customrsms.ket_lain,suketkk_bpjstk_customrsms.kd_dokter,dokter.nm_dokter, "+
                        "suketkk_bpjstk_customrsms.jenis_dokter from reg_periksa "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                        "inner join suketkk_bpjstk_customrsms on reg_periksa.no_rawat=suketkk_bpjstk_customrsms.no_rawat " +
                        "inner join dokter on suketkk_bpjstk_customrsms.kd_dokter=dokter.kd_dokter " +
                        "where suketkk_bpjstk_customrsms.no_rawat='"+tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()+"'",param);
        }
    }//GEN-LAST:event_MnCetakSuketActionPerformed

    private void NIKKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_NIKKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_NIKKeyPressed

    private void TglKecelakaanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglKecelakaanKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglKecelakaanKeyPressed

    private void PemberiKerjaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PemberiKerjaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_PemberiKerjaKeyPressed

    private void AnamnesaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AnamnesaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_AnamnesaKeyPressed

    private void PemriksaanFisikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PemriksaanFisikKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_PemriksaanFisikKeyPressed

    private void TatalaksanaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TatalaksanaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TatalaksanaKeyPressed

    private void KetKomplikasiKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetKomplikasiKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KetKomplikasiKeyPressed

    private void DiagnosaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DiagnosaKeyPressed

    private void OPHasil1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPHasil1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_OPHasil1ActionPerformed

    private void OPHasil2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPHasil2ActionPerformed
        if(OPHasil2.isSelected()==true){
           KetCacat.setEnabled(true);
           KetCacat.setEditable(true);
        }else{
           KetCacat.setEnabled(false);
           KetCacat.setEditable(false);
        }
    }//GEN-LAST:event_OPHasil2ActionPerformed

    private void KetCacatFungsi2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetCacatFungsi2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KetCacatFungsi2KeyPressed

    private void OPHasil3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPHasil3ActionPerformed
        if(OPHasil3.isSelected()==true){
           KetCacatFungsi1.setEnabled(true);
           KetCacatFungsi1.setEditable(true);
           KetCacatFungsi2.setEnabled(true);
           KetCacatFungsi2.setEditable(true);
           KetCacatFungsi3.setEnabled(true);
           KetCacatFungsi3.setEditable(true);
        }else{
           KetCacatFungsi1.setEnabled(false);
           KetCacatFungsi1.setEditable(false);
           KetCacatFungsi2.setEnabled(false);
           KetCacatFungsi2.setEditable(false);
           KetCacatFungsi3.setEnabled(false);
           KetCacatFungsi3.setEditable(false);
        }
    }//GEN-LAST:event_OPHasil3ActionPerformed

    private void KetCacatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetCacatKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KetCacatKeyPressed

    private void KetCacatFungsi1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetCacatFungsi1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KetCacatFungsi1KeyPressed

    private void KetCacatFungsi3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetCacatFungsi3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KetCacatFungsi3KeyPressed

    private void OPHasil4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPHasil4ActionPerformed
        if(OPHasil4.isSelected()==true){
           ketProtesha.setEnabled(true);
           ketProtesha.setEditable(true);
        }else{
           ketProtesha.setEnabled(false);
           ketProtesha.setEditable(false);
        }
    }//GEN-LAST:event_OPHasil4ActionPerformed

    private void ketProteshaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ketProteshaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketProteshaKeyPressed

    private void OPHasil6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPHasil6ActionPerformed
        if(OPHasil6.isSelected()==true){
           ketOrtesha.setEnabled(true);
           ketOrtesha.setEditable(true);
        }else {
           ketOrtesha.setEnabled(false);
           ketOrtesha.setEditable(false);
        }
    }//GEN-LAST:event_OPHasil6ActionPerformed

    private void ketOrteshaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ketOrteshaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_ketOrteshaKeyPressed

    private void OPHasil7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPHasil7ActionPerformed
        if(OPHasil7.isSelected()==true){
           TglMeninggal.setEnabled(true);
           TglMeninggal.setEditable(true);
        }else {
           TglMeninggal.setEnabled(false);
           TglMeninggal.setEditable(false);
        }
    }//GEN-LAST:event_OPHasil7ActionPerformed

    private void TglMeninggalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglMeninggalKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglMeninggalKeyPressed

    private void OPSembuh1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPSembuh1ActionPerformed
        if(OPSembuh1.isSelected()==true){
            KetSembuh.setEnabled(true);
            KetSembuh.setEditable(true);
        }else{
           KetSembuh.setEnabled(false);
            KetSembuh.setEditable(false);
        }
    }//GEN-LAST:event_OPSembuh1ActionPerformed

    private void KetSembuhKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetSembuhKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KetSembuhKeyPressed

    private void OPSembuh2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPSembuh2ActionPerformed
        if(OPSembuh2.isSelected()==true){
            KetSembuh1.setEnabled(true);
            KetSembuh1.setEditable(true);
        }else{
           KetSembuh1.setEnabled(false);
            KetSembuh1.setEditable(false);
        }
    }//GEN-LAST:event_OPSembuh2ActionPerformed

    private void KetSembuh1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetSembuh1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KetSembuh1KeyPressed

    private void OPSembuh3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPSembuh3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_OPSembuh3ActionPerformed

    private void TglPengobatan1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglPengobatan1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPengobatan1KeyPressed

    private void TglPengobatan2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglPengobatan2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglPengobatan2KeyPressed

    private void TglistirahatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglistirahatKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglistirahatKeyPressed

    private void Tglistirahat2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Tglistirahat2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_Tglistirahat2KeyPressed

    private void KetLainKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KetLainKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KetLainKeyPressed

    private void Kompli1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Kompli1ActionPerformed
        if(Kompli1.isSelected()==true){
           KetKomplikasi.setEnabled(false);
           KetKomplikasi.setEditable(false);
        }else if(Kompli1.isSelected()==false){
           KetKomplikasi.setEnabled(false);
           KetKomplikasi.setEditable(false);
        }
    }//GEN-LAST:event_Kompli1ActionPerformed

    private void Kompli2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Kompli2ActionPerformed
        if(Kompli2.isSelected()==true){
           KetKomplikasi.setEnabled(true);
           KetKomplikasi.setEditable(true);
        }else if(Kompli2.isSelected()==false){
           KetKomplikasi.setEnabled(false);
           KetKomplikasi.setEditable(false);
        }
    }//GEN-LAST:event_Kompli2ActionPerformed

    private void JenisDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_JenisDokterKeyPressed
   
    }//GEN-LAST:event_JenisDokterKeyPressed

    private void BtnPeriksaFisikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPeriksaFisikActionPerformed
        if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            caritriaseigd.setNoRawat(TNoRw.getText());
            caritriaseigd.tampil();
            caritriaseigd.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            caritriaseigd.setLocationRelativeTo(internalFrame1);
            caritriaseigd.setVisible(true);
        }
    }//GEN-LAST:event_BtnPeriksaFisikActionPerformed

    private void BtnPeriksaFisik1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPeriksaFisik1ActionPerformed
        if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            caritriaseigdsekunder.setNoRawat(TNoRw.getText());
            caritriaseigdsekunder.tampil();
            caritriaseigdsekunder.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            caritriaseigdsekunder.setLocationRelativeTo(internalFrame1);
            caritriaseigdsekunder.setVisible(true);
        }
    }//GEN-LAST:event_BtnPeriksaFisik1ActionPerformed

    private void BtnPeriksaFisik2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPeriksaFisik2ActionPerformed
         if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            caritriaseigdttv.setNoRawat(TNoRw.getText());
            caritriaseigdttv.tampil();
            caritriaseigdttv.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            caritriaseigdttv.setLocationRelativeTo(internalFrame1);
            caritriaseigdttv.setVisible(true);
        }
    }//GEN-LAST:event_BtnPeriksaFisik2ActionPerformed

    private void OPLamaPengobatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPLamaPengobatanActionPerformed
        if(OPLamaPengobatan.isSelected()==true){
           TglPengobatan1.setEnabled(true);
           TglPengobatan1.setEditable(true);
           TglPengobatan2.setEnabled(true);
           TglPengobatan2.setEditable(true);
        }else {
           TglPengobatan1.setEnabled(false);
           TglPengobatan1.setEditable(false);
           TglPengobatan2.setEnabled(false);
           TglPengobatan2.setEditable(false);
        }
    }//GEN-LAST:event_OPLamaPengobatanActionPerformed

    private void OPLamaIstirahatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OPLamaIstirahatActionPerformed
        if(OPLamaIstirahat.isSelected()==true){
           Tglistirahat.setEnabled(true);
           Tglistirahat.setEditable(true);
           Tglistirahat2.setEnabled(true);
           Tglistirahat2.setEditable(true);
        }else {
           Tglistirahat.setEnabled(false);
           Tglistirahat.setEditable(false);
           Tglistirahat2.setEnabled(false);
           Tglistirahat2.setEditable(false);
           
        }
    }//GEN-LAST:event_OPLamaIstirahatActionPerformed

    private void BtnPeriksaFisik3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPeriksaFisik3ActionPerformed
        if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            carikeluhanralan.setNoRawat(TNoRw.getText());
            carikeluhanralan.tampil();
            carikeluhanralan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            carikeluhanralan.setLocationRelativeTo(internalFrame1);
            carikeluhanralan.setVisible(true);
        }
    }//GEN-LAST:event_BtnPeriksaFisik3ActionPerformed

    private void BtnPeriksaFisik4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPeriksaFisik4ActionPerformed
        if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            carittvkepralan.setNoRawat(TNoRw.getText());
            carittvkepralan.tampil();
            carittvkepralan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            carittvkepralan.setLocationRelativeTo(internalFrame1);
            carittvkepralan.setVisible(true);
        }
    }//GEN-LAST:event_BtnPeriksaFisik4ActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            SuketBPJSTK dialog = new SuketBPJSTK(new javax.swing.JFrame(), true);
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
    private widget.TextArea Anamnesa;
    private widget.Button BtnAll;
    private widget.Button BtnCari;
    private widget.Button BtnDokter;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPeriksaFisik;
    private widget.Button BtnPeriksaFisik1;
    private widget.Button BtnPeriksaFisik2;
    private widget.Button BtnPeriksaFisik3;
    private widget.Button BtnPeriksaFisik4;
    private widget.Button BtnSimpan;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextBox Diagnosa;
    private widget.PanelBiasa FormInput;
    private widget.ComboBox JenisDokter;
    private widget.TextBox Jk;
    private widget.TextBox KdDokter;
    private widget.TextBox KetCacat;
    private widget.TextBox KetCacatFungsi1;
    private widget.TextBox KetCacatFungsi2;
    private widget.TextBox KetCacatFungsi3;
    private widget.TextBox KetKomplikasi;
    private widget.TextArea KetLain;
    private widget.TextBox KetSembuh;
    private widget.TextBox KetSembuh1;
    private javax.swing.JRadioButton Kompli1;
    private javax.swing.JRadioButton Kompli2;
    private widget.Label LCount;
    private widget.editorpane LoadHTML;
    private javax.swing.JMenuItem MnCetakSuket;
    private widget.TextBox NIK;
    private widget.TextBox NmDokter;
    private widget.TextBox NoPeserta;
    private javax.swing.JCheckBox OPHasil1;
    private javax.swing.JCheckBox OPHasil2;
    private javax.swing.JCheckBox OPHasil3;
    private javax.swing.JCheckBox OPHasil4;
    private javax.swing.JCheckBox OPHasil6;
    private javax.swing.JCheckBox OPHasil7;
    private javax.swing.JCheckBox OPLamaIstirahat;
    private javax.swing.JCheckBox OPLamaPengobatan;
    private javax.swing.JCheckBox OPSembuh1;
    private javax.swing.JCheckBox OPSembuh2;
    private javax.swing.JCheckBox OPSembuh3;
    private widget.TextBox PemberiKerja;
    private widget.TextArea PemriksaanFisik;
    private widget.ScrollPane Scroll;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private javax.swing.JTabbedPane TabRawat;
    private widget.TextArea Tatalaksana;
    private widget.Tanggal TglAsuhan;
    private widget.Tanggal TglKecelakaan;
    private widget.TextBox TglLahir;
    private widget.Tanggal TglMeninggal;
    private widget.Tanggal TglPengobatan1;
    private widget.Tanggal TglPengobatan2;
    private widget.Tanggal Tglistirahat;
    private widget.Tanggal Tglistirahat2;
    private javax.swing.ButtonGroup buttonGroup1;
    private widget.InternalFrame internalFrame1;
    private widget.InternalFrame internalFrame2;
    private widget.InternalFrame internalFrame3;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel19;
    private widget.Label jLabel21;
    private widget.Label jLabel33;
    private widget.Label jLabel34;
    private widget.Label jLabel35;
    private widget.Label jLabel36;
    private widget.Label jLabel37;
    private widget.Label jLabel38;
    private widget.Label jLabel39;
    private widget.Label jLabel40;
    private widget.Label jLabel43;
    private widget.Label jLabel44;
    private widget.Label jLabel45;
    private widget.Label jLabel46;
    private widget.Label jLabel47;
    private widget.Label jLabel48;
    private widget.Label jLabel49;
    private widget.Label jLabel51;
    private widget.Label jLabel52;
    private widget.Label jLabel53;
    private widget.Label jLabel54;
    private widget.Label jLabel55;
    private widget.Label jLabel56;
    private widget.Label jLabel57;
    private widget.Label jLabel58;
    private widget.Label jLabel59;
    private widget.Label jLabel6;
    private widget.Label jLabel60;
    private widget.Label jLabel61;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JSeparator jSeparator1;
    private widget.TextBox ketOrtesha;
    private widget.TextBox ketProtesha;
    private widget.Label label11;
    private widget.Label label12;
    private widget.Label label14;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane14;
    private widget.ScrollPane scrollPane15;
    private widget.ScrollPane scrollPane16;
    private widget.ScrollPane scrollPane17;
    private widget.Table tbObat;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            if(TCari.getText().trim().equals("")){
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir, "+
                        "suketkk_bpjstk_customrsms.no_peserta,suketkk_bpjstk_customrsms.nik,suketkk_bpjstk_customrsms.nm_pemberi_kerja,suketkk_bpjstk_customrsms.tgl_kecelakaan, "+
                        "suketkk_bpjstk_customrsms.tgl_pemeriksaan,suketkk_bpjstk_customrsms.anamnesa,suketkk_bpjstk_customrsms.pemeriksaan_fisik,suketkk_bpjstk_customrsms.tata_laksana, "+
                        "suketkk_bpjstk_customrsms.diagnosa,suketkk_bpjstk_customrsms.komplikasi,suketkk_bpjstk_customrsms.ket_komplikasi,suketkk_bpjstk_customrsms.hasil_tanpa_cacat, "+
                        "suketkk_bpjstk_customrsms.hasil_cacat_anatomi,suketkk_bpjstk_customrsms.ket_cacat_anatiomi,suketkk_bpjstk_customrsms.hasil_cacat_fungsi,suketkk_bpjstk_customrsms.ket_hasil_cacat_fungsi_1, "+
                        "suketkk_bpjstk_customrsms.ket_hasil_cacat_fungsi_2,suketkk_bpjstk_customrsms.ket_hasil_cacat_fungsi_3,suketkk_bpjstk_customrsms.prothesa,suketkk_bpjstk_customrsms.ket_prothesa, "+
                        "suketkk_bpjstk_customrsms.orthesa,suketkk_bpjstk_customrsms.ket_orthesa,suketkk_bpjstk_customrsms.tgl_meninggal,suketkk_bpjstk_customrsms.jam_meninggal,suketkk_bpjstk_customrsms.sembuh_biasa, "+
                        "suketkk_bpjstk_customrsms.ket_sembuh_biasa,suketkk_bpjstk_customrsms.sembuh_ringan,suketkk_bpjstk_customrsms.ket_sembuh_ringan,suketkk_bpjstk_customrsms.tidak_bekerja,suketkk_bpjstk_customrsms.tgl_awal_perawatan, "+
                        "suketkk_bpjstk_customrsms.tgl_akhir_perawatan,suketkk_bpjstk_customrsms.tgl_awal_istirahat,suketkk_bpjstk_customrsms.tgl_akhir_istirahat,suketkk_bpjstk_customrsms.ket_lain,suketkk_bpjstk_customrsms.kd_dokter,dokter.nm_dokter, "+
                        "suketkk_bpjstk_customrsms.jenis_dokter from reg_periksa "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                        "inner join suketkk_bpjstk_customrsms on reg_periksa.no_rawat=suketkk_bpjstk_customrsms.no_rawat " +
                        "inner join dokter on suketkk_bpjstk_customrsms.kd_dokter=dokter.kd_dokter " +
                        "where suketkk_bpjstk_customrsms.tgl_pemeriksaan BETWEEN ? AND ? order by suketkk_bpjstk_customrsms.tgl_pemeriksaan");
            }else{
                ps=koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,pasien.no_rkm_medis,pasien.nm_pasien,if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,"+
                        "suketkk_bpjstk_customrsms.no_peserta,suketkk_bpjstk_customrsms.nik,suketkk_bpjstk_customrsms.nm_pemberi_kerja,suketkk_bpjstk_customrsms.tgl_kecelakaan, "+
                        "suketkk_bpjstk_customrsms.tgl_pemeriksaan,suketkk_bpjstk_customrsms.anamnesa,suketkk_bpjstk_customrsms.pemeriksaan_fisik,suketkk_bpjstk_customrsms.tata_laksana,"+
                        "suketkk_bpjstk_customrsms.diagnosa,suketkk_bpjstk_customrsms.komplikasi,suketkk_bpjstk_customrsms.ket_komplikasi,suketkk_bpjstk_customrsms.hasil_tanpa_cacat, "+
                        "suketkk_bpjstk_customrsms.hasil_cacat_anatomi,suketkk_bpjstk_customrsms.ket_cacat_anatiomi,suketkk_bpjstk_customrsms.hasil_cacat_fungsi,suketkk_bpjstk_customrsms.ket_hasil_cacat_fungsi_1, "+
                        "suketkk_bpjstk_customrsms.ket_hasil_cacat_fungsi_2,suketkk_bpjstk_customrsms.ket_hasil_cacat_fungsi_3,suketkk_bpjstk_customrsms.prothesa,suketkk_bpjstk_customrsms.ket_prothesa, "+
                        "suketkk_bpjstk_customrsms.orthesa,suketkk_bpjstk_customrsms.ket_orthesa,suketkk_bpjstk_customrsms.tgl_meninggal,suketkk_bpjstk_customrsms.jam_meninggal,suketkk_bpjstk_customrsms.sembuh_biasa, "+
                        "suketkk_bpjstk_customrsms.ket_sembuh_biasa,suketkk_bpjstk_customrsms.sembuh_ringan,suketkk_bpjstk_customrsms.ket_sembuh_ringan,suketkk_bpjstk_customrsms.tidak_bekerja,suketkk_bpjstk_customrsms.tgl_awal_perawatan, "+
                        "suketkk_bpjstk_customrsms.tgl_akhir_perawatan,suketkk_bpjstk_customrsms.tgl_awal_istirahat,suketkk_bpjstk_customrsms.tgl_akhir_istirahat,suketkk_bpjstk_customrsms.ket_lain,suketkk_bpjstk_customrsms.kd_dokter,dokter.nm_dokter, "+
                        "suketkk_bpjstk_customrsms.jenis_dokter from reg_periksa "+
                        "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                        "inner join suketkk_bpjstk_customrsms on reg_periksa.no_rawat=suketkk_bpjstk_customrsms.no_rawat " +
                        "inner join dokter on suketkk_bpjstk_customrsms.kd_dokter=dokter.kd_dokter " +
                        "where suketkk_bpjstk_customrsms.tgl_pemeriksaan BETWEEN ? AND ? and (reg_periksa.no_rawat like ? or pasien.no_rkm_medis like ? or pasien.nm_pasien like ? or suketkk_bpjstk_customrsms.kd_dokter like ? or dokter.nm_dokter like ?) order by suketkk_bpjstk_customrsms.tgl_pemeriksaan");
            }
                
            try {
                if(TCari.getText().trim().equals("")){
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                }else{
                    ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                    ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }   
                rs=ps.executeQuery();
                while(rs.next()){
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),
                        rs.getString("no_rkm_medis"),
                        rs.getString("nm_pasien"),
                        rs.getString("tgl_lahir"),
                        rs.getString("jk"),
                        rs.getString("no_peserta"),
                        rs.getString("nik"),
                        rs.getString("nm_pemberi_kerja"),
                        rs.getString("tgl_kecelakaan"),
                        rs.getString("tgl_pemeriksaan"),
                        rs.getString("anamnesa"),
                        rs.getString("pemeriksaan_fisik"),
                        rs.getString("tata_laksana"),
                        rs.getString("diagnosa"),
                        rs.getString("komplikasi"),
                        rs.getString("ket_komplikasi"),
                        rs.getString("hasil_tanpa_cacat"),
                        rs.getString("hasil_cacat_anatomi"),
                        rs.getString("ket_cacat_anatiomi"),
                        rs.getString("hasil_cacat_fungsi"),
                        rs.getString("ket_hasil_cacat_fungsi_1"),
                        rs.getString("ket_hasil_cacat_fungsi_2"),
                        rs.getString("ket_hasil_cacat_fungsi_3"),
                        rs.getString("prothesa"),
                        rs.getString("ket_prothesa"),
                        rs.getString("orthesa"),
                        rs.getString("ket_orthesa"),
                        rs.getString("tgl_meninggal"),
                        rs.getString("jam_meninggal"),
                        rs.getString("sembuh_biasa"),
                        rs.getString("ket_sembuh_biasa"),
                        rs.getString("sembuh_ringan"),
                        rs.getString("ket_sembuh_ringan"),
                        rs.getString("tidak_bekerja"),
                        rs.getString("tgl_awal_perawatan"),
                        rs.getString("tgl_akhir_perawatan"),
                        rs.getString("tgl_awal_istirahat"),
                        rs.getString("tgl_akhir_istirahat"),
                        rs.getString("ket_lain"),
                        rs.getString("kd_dokter"),
                        rs.getString("nm_dokter"),
                        rs.getString("jenis_dokter"),
                             
                        
                    });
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
            
        }catch(Exception e){
            System.out.println("Notifikasi : "+e);
        }
        LCount.setText(""+tabMode.getRowCount());
    }

    public void emptTeks() {
        JenisDokter.setSelectedIndex(0);
        TglAsuhan.setDate(new Date());
        NoPeserta.setText("");
        NIK.setText("");
        PemberiKerja.setText("");
        TglKecelakaan.setDate(new Date());
        Anamnesa.setText("");
        PemriksaanFisik.setText("");
        Tatalaksana.setText("");
        Diagnosa.setText("");
        Kompli1.setSelected(true);
        Kompli2.setSelected(false);
        KetKomplikasi.setText("");
        OPHasil1.setSelected(false);
        OPHasil2.setSelected(false);
        KetCacat.setText("");
        OPHasil3.setSelected(false);
        KetCacatFungsi1.setText("");
        KetCacatFungsi2.setText("");
        KetCacatFungsi3.setText("");
        OPHasil4.setSelected(false);
        ketProtesha.setText("");
        OPHasil6.setSelected(false);
        ketOrtesha.setText("");
        OPHasil7.setSelected(false);
        TglMeninggal.setDate(new Date());
        TglMeninggal.setEnabled(false);
        TglMeninggal.setEditable(false);
        OPSembuh1.setSelected(false);
        OPSembuh2.setSelected(false);
        OPSembuh3.setSelected(false);
        KetSembuh.setText("");
        KetSembuh1.setText("");
        TglPengobatan1.setDate(new Date());
        TglPengobatan2.setDate(new Date());
        Tglistirahat.setDate(new Date());
        Tglistirahat2.setDate(new Date());
        KetLain.setText("");
        
        OPLamaPengobatan.setSelected(false);
        TglPengobatan1.setDate(new Date());
        TglPengobatan2.setDate(new Date());
        TglPengobatan1.setEnabled(false);
        TglPengobatan1.setEditable(false);
        TglPengobatan2.setEnabled(false);
        TglPengobatan2.setEditable(false);
        OPLamaIstirahat.setSelected(false);
        Tglistirahat.setDate(new Date());
        Tglistirahat2.setDate(new Date());
        Tglistirahat.setEnabled(false);
        Tglistirahat.setEditable(false);
        Tglistirahat2.setEnabled(false);
        Tglistirahat2.setEditable(false);
        TabRawat.setSelectedIndex(0);
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()); 
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            TglLahir.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            Jk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()); 
            NoPeserta.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());
            NIK.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            PemberiKerja.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());
            Valid.SetTgl(TglKecelakaan,tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());
            Valid.SetTgl(TglAsuhan,tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());
            Anamnesa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());
            PemriksaanFisik.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());
            Tatalaksana.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            Diagnosa.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());
            //komplikasi
            if (tbObat.getValueAt(tbObat.getSelectedRow(),14).toString().equals("ya")) {
                Kompli1.setSelected(false);
                Kompli2.setSelected(true);
                KetKomplikasi.setEnabled(true);
                KetKomplikasi.setEditable(true);
                KetKomplikasi.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());
            }else{
                Kompli1.setSelected(true);
                Kompli2.setSelected(false);
                KetKomplikasi.setEnabled(false);
                KetKomplikasi.setEditable(false);
                KetKomplikasi.setText("");
            }
            //sembuh tannpa cacat
            if (tbObat.getValueAt(tbObat.getSelectedRow(),16).toString().equals("ya")) {
                OPHasil1.setSelected(true);
            }else{
                OPHasil1.setSelected(false);
            }
            //cacat anatomi
            if (tbObat.getValueAt(tbObat.getSelectedRow(),17).toString().equals("ya")) {
                OPHasil2.setSelected(true);
                KetCacat.setEnabled(true);
                KetCacat.setEditable(true);
                KetCacat.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            }else{
                OPHasil2.setSelected(false);
                KetCacat.setEnabled(false);
                KetCacat.setEditable(false);
                KetCacat.setText("");
            }
            //cacat fungsi
            if (tbObat.getValueAt(tbObat.getSelectedRow(),19).toString().equals("ya")) {
                OPHasil3.setSelected(true);
                KetCacatFungsi1.setEnabled(true);
                KetCacatFungsi1.setEditable(true);
                KetCacatFungsi1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
                KetCacatFungsi2.setEnabled(true);
                KetCacatFungsi2.setEditable(true);
                KetCacatFungsi2.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
                KetCacatFungsi3.setEnabled(true);
                KetCacatFungsi3.setEditable(true);
                KetCacatFungsi3.setText(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            }else{
                OPHasil3.setSelected(false);
                KetCacatFungsi1.setEnabled(false);
                KetCacatFungsi1.setEditable(false);
                KetCacatFungsi1.setText("");
                KetCacatFungsi2.setEnabled(false);
                KetCacatFungsi2.setEditable(false);
                KetCacatFungsi2.setText("");
                KetCacatFungsi3.setEnabled(false);
                KetCacatFungsi3.setEditable(false);
                KetCacatFungsi3.setText("");
            }
            //protesha
            if (tbObat.getValueAt(tbObat.getSelectedRow(),23).toString().equals("ya")) {
                OPHasil4.setSelected(true);
                ketProtesha.setEnabled(true);
                ketProtesha.setEditable(true);
                ketProtesha.setText(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
            }else{
                OPHasil4.setSelected(false);
                ketProtesha.setEnabled(false);
                ketProtesha.setEditable(false);
                ketProtesha.setText("");
            }
            //ortesha
            if (tbObat.getValueAt(tbObat.getSelectedRow(),25).toString().equals("ya")) {
                OPHasil6.setSelected(true);
                ketOrtesha.setEnabled(true);
                ketOrtesha.setEditable(true);
                ketOrtesha.setText(tbObat.getValueAt(tbObat.getSelectedRow(),26).toString());
            }else{
                OPHasil6.setSelected(false);
                ketOrtesha.setEnabled(false);
                ketOrtesha.setEditable(false);
                ketOrtesha.setText("");
            }
            //tgl meninggal
            if (!tbObat.getValueAt(tbObat.getSelectedRow(),27).toString().equals("0001-01-01")) {
                OPHasil7.setSelected(true);
                TglMeninggal.setEditable(true);
                TglMeninggal.setEnabled(true);
                //System.out.println(tbObat.getValueAt(tbObat.getSelectedRow(),27).toString()+" "+tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
                Valid.SetTgl2(TglMeninggal,tbObat.getValueAt(tbObat.getSelectedRow(),27).toString()+" "+tbObat.getValueAt(tbObat.getSelectedRow(),28).toString());
            }else{
                OPHasil7.setSelected(false);
                TglMeninggal.setEditable(false);
                TglMeninggal.setEnabled(false);
            }
            //sembuh biasa
            if (tbObat.getValueAt(tbObat.getSelectedRow(),29).toString().equals("ya")) {
                OPSembuh1.setSelected(true);
                KetSembuh.setEnabled(true);
                KetSembuh.setEditable(true);
                KetSembuh.setText(tbObat.getValueAt(tbObat.getSelectedRow(),30).toString());
            }else{
                OPSembuh1.setSelected(false);
                KetSembuh.setEnabled(false);
                KetSembuh.setEditable(false);
                KetSembuh.setText("");
            }
            
            //sembuh ringan
            if (tbObat.getValueAt(tbObat.getSelectedRow(),31).toString().equals("ya")) {
                OPSembuh2.setSelected(true);
                KetSembuh1.setEnabled(true);
                KetSembuh1.setEditable(true);
                KetSembuh1.setText(tbObat.getValueAt(tbObat.getSelectedRow(),32).toString());
            }else{
                OPSembuh2.setSelected(false);
                KetSembuh1.setEnabled(false);
                KetSembuh1.setEditable(false);
                KetSembuh1.setText("");
            }
            
            //tdk bekerja
            if (tbObat.getValueAt(tbObat.getSelectedRow(),33).toString().equals("ya")) {
                OPSembuh3.setSelected(true);
            }else{
                OPSembuh3.setSelected(false);
            }
            
           //tgl perawatan
            if (!tbObat.getValueAt(tbObat.getSelectedRow(),34).toString().equals("0001-01-01")) {
                OPLamaPengobatan.setSelected(true);
                TglPengobatan1.setEditable(true);
                TglPengobatan1.setEnabled(true);
                TglPengobatan2.setEditable(true);
                TglPengobatan2.setEnabled(true);
                
                Valid.SetTgl(TglPengobatan1,tbObat.getValueAt(tbObat.getSelectedRow(),34).toString());
                Valid.SetTgl(TglPengobatan2,tbObat.getValueAt(tbObat.getSelectedRow(),35).toString());
            }else{
                OPLamaPengobatan.setSelected(false);
                TglPengobatan1.setEditable(false);
                TglPengobatan1.setEnabled(false);
                TglPengobatan2.setEditable(false);
                TglPengobatan2.setEnabled(false);
            }
            
            //tgl istirahat
            if (!tbObat.getValueAt(tbObat.getSelectedRow(),36).toString().equals("0001-01-01")) {
                OPLamaIstirahat.setSelected(true);
                Tglistirahat.setEditable(true);
                Tglistirahat.setEnabled(true);
                Tglistirahat2.setEditable(true);
                Tglistirahat2.setEnabled(true);
                
                Valid.SetTgl(Tglistirahat,tbObat.getValueAt(tbObat.getSelectedRow(),36).toString());
                Valid.SetTgl(Tglistirahat2,tbObat.getValueAt(tbObat.getSelectedRow(),37).toString());
            }else{
                OPLamaIstirahat.setSelected(false);
                Tglistirahat.setEditable(false);
                Tglistirahat.setEnabled(false);
                Tglistirahat2.setEditable(false);
                Tglistirahat2.setEnabled(false);
            }

            //ket lain
            KetLain.setText(tbObat.getValueAt(tbObat.getSelectedRow(),38).toString());
            
            //nama dokter
            //KdDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),39).toString());
            //NmDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),40).toString());
            
            //jenis dokter
            JenisDokter.setSelectedItem(tbObat.getValueAt(tbObat.getSelectedRow(),41).toString());
            
        }
    }

    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien, if(pasien.jk='L','Laki-Laki','Perempuan') as jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi "+
                    "from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    Jk.setText(rs.getString("jk"));
                    TglLahir.setText(rs.getString("tgl_lahir"));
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
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }
 
    public void setNoRm(String norwt,Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
        DTPCari2.setDate(tgl2);
        isRawat();
        isCekPasien();
        cekDiagnosaRanap(); 
    }
    

    public void isCek(){
//        BtnSimpan.setEnabled(akses.getpenilaian_awal_medis_igd());
//        BtnHapus.setEnabled(akses.getpenilaian_awal_medis_igd());
//        BtnEdit.setEnabled(akses.getpenilaian_awal_medis_igd());
//        BtnEdit.setEnabled(akses.getpenilaian_awal_medis_igd());
        if(akses.getjml2()>=1){
            KdDokter.setEditable(false);
            //BtnDokter.setEnabled(false);
            BtnDokter.setEnabled(true);
            KdDokter.setText(akses.getkode());
            NmDokter.setText(dokter.tampil3(KdDokter.getText()));
            if(NmDokter.getText().equals("")){
                KdDokter.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan Dokter...!!");
            }
        }            
    }
    
    public void setTampil(){
       TabRawat.setSelectedIndex(1);
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from suketkk_bpjstk_customrsms where no_rawat=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
         
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            TabRawat.setSelectedIndex(1);
            emptTeks();
       }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

    private void ganti() {
        checksimpan();
        if(Sequel.mengedittf(
                "suketkk_bpjstk_customrsms",
                "no_rawat=?",
                "no_rawat=?,no_peserta=?,nik=?,nm_pemberi_kerja=?,"
              + "tgl_kecelakaan=?,tgl_pemeriksaan=?,anamnesa=?,pemeriksaan_fisik=?,tata_laksana=?,diagnosa=?,komplikasi=?,ket_komplikasi=?,hasil_tanpa_cacat=?,"
              + "hasil_cacat_anatomi=?,ket_cacat_anatiomi=?,hasil_cacat_fungsi=?,ket_hasil_cacat_fungsi_1=?,ket_hasil_cacat_fungsi_2=?,ket_hasil_cacat_fungsi_3=?,"
              + "prothesa=?,ket_prothesa=?,orthesa=?,ket_orthesa=?,tgl_meninggal=?,jam_meninggal=?,sembuh_biasa=?,ket_sembuh_biasa=?,sembuh_ringan=?,ket_sembuh_ringan=?,tidak_bekerja=?,tgl_awal_perawatan=?,tgl_akhir_perawatan=?,tgl_awal_istirahat=?,tgl_akhir_istirahat=?,ket_lain=?,kd_dokter=?,jenis_dokter=?",
                38,new String[]{
                TNoRw.getText(),
                NoPeserta.getText(),
                NIK.getText(),
                PemberiKerja.getText(),
                Valid.SetTgl(TglKecelakaan.getSelectedItem()+""),
                Valid.SetTgl(TglAsuhan.getSelectedItem()+""),
                Anamnesa.getText(),
                PemriksaanFisik.getText(),
                Tatalaksana.getText(),
                Diagnosa.getText(),
                komplikasi,
                ket_komplikasi,
                hasil_tanpa_cacat,
                hasil_cacat_anatomi,
                ket_cacat_anatiomi,
                hasil_cacat_fungsi,
                ket_hasil_cacat_fungsi_1,
                ket_hasil_cacat_fungsi_2,
                ket_hasil_cacat_fungsi_3,
                prothesa,
                ket_prothesa,
                orthesa,
                ket_orthesa,
                tgl_meninggal,
                jam_meninggal,
                sembuh_biasa,
                ket_sembuh_biasa,
                sembuh_ringan,
                ket_sembuh_ringan,
                tidak_bekerja,
                tgl_prw1,
                tgl_prw2,
                tgl_rehat1,
                tgl_rehat2,
                KetLain.getText(),
                KdDokter.getText(),
                JenisDokter.getSelectedItem().toString(),
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
            })==true){
               tampil();
               emptTeks();
               TabRawat.setSelectedIndex(1);
        }
    }
    
    private void cekDiagnosaRanap() {
        try {
            ps=koneksi.prepareStatement(
                    "select kamar_inap.diagnosa_awal from kamar_inap WHERE kamar_inap.no_rawat=? order by kamar_inap.tgl_keluar desc,kamar_inap.jam_keluar desc limit 1");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    Diagnosa.setText(rs.getString("diagnosa_awal"));  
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
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }
    
    private void isCekPasien(){
        try {
            ps=koneksi.prepareStatement(
                    "select pasien.no_ktp FROM pasien WHERE pasien.no_rkm_medis=?");
            try {
                ps.setString(1,TNoRM.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    NIK.setText(rs.getString("no_ktp"));  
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
        } catch (Exception e) {
            System.out.println("Notif : "+e);
        }
    }
    
    public void setNoRm(String norwt,Date tgl1,Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText("");
        DTPCari1.setDate(tgl1);
        DTPCari2.setDate(tgl2);
        isRawat();
    }
    
     
}
