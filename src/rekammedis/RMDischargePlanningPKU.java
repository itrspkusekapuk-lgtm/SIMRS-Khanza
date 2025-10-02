/*
 * by MAs ElKhanza
 */


package rekammedis;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JCheckBox;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import kepegawaian.DlgCariPegawai;
import uz.ncipro.calendar.JDateTimePicker;
import rekammedis.RMVerifDischargePlanning;
/**
 *
 * @author perpustakaan
 */
public final class RMDischargePlanningPKU extends javax.swing.JDialog {
    private final DefaultTableModel tabMode;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps;
    private ResultSet rs;
    private int i=0;
    private RMVerifDischargePlanning perawatpj=new RMVerifDischargePlanning(null,false);
    private List<DlgCariPegawai> pegawaiList = new ArrayList<>();
    private StringBuilder htmlContent;
    private String pilihan="", kode_pegawai_a1,tgl_a1,kode_pegawai_a2,tgl_a2,
           kode_pegawai_B1,tgl_B1,kode_pegawai_B2,tgl_B2,kode_pegawai_B3,tgl_B3,
           kode_pegawai_B4,tgl_B4,kode_pegawai_B5,tgl_B5,kode_pegawai_B6,tgl_B6,
           kode_pegawai_B7,tgl_B7,kode_pegawai_B8,tgl_B8,kode_pegawai_B9,tgl_B9,
           kode_pegawai_B10,tgl_B10,kode_pegawai_B11,tgl_B11,kode_pegawai_B12,tgl_B12,
           kode_pegawai_C1,tgl_C1,kode_pegawai_C2,tgl_C2,kode_pegawai_C3,tgl_C3,
           kode_pegawai_C4,tgl_C4,kode_pegawai_C5,tgl_C5,kode_pegawai_C6,tgl_C6,
           kode_pegawai_C7,tgl_C7,kode_pegawai_C8,tgl_C8,kode_pegawai_C9,tgl_C9;
    
    
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMDischargePlanningPKU(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        for (int i = 0; i < 23; i++) {
            final DlgCariPegawai pegawai = new DlgCariPegawai(null, false); // Membuat pegawai final
            pegawaiList.add(pegawai);

            // Menambahkan WindowListener ke setiap pegawai
            final int index = i; // Membuat indeks final
            pegawai.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    handleWindowClosed(pegawai, index);
                }
            });
        }
        
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat","No.RM","Nama Pasien","Tgl.Lahir","J.K.","Masuk Dirawat","Rencana Pulang","Diagnosa Medis","Alasan Masuk / Dirawat",
            "Pengaruh RI Pasien & Keluarga","Keterangan Pengaruh RI Pasien & Keluarga","Pengaruh RI Pekerjaan/Sekolah","Keterangan Pengaruh RI Pekerjaan/Sekolah",
            "Pengaruh RI Keuangan","Keterangan Pengaruh RI Keuangan","Antisipasi Masalah","Keterangan Antisipasi Masalah","Bantuan Diperlukan","Keterangan Bantuan Diperlukan", 
            "Membantu Keperluan","Keterangan Yang Membantu Keperluan","Tinggal Sendiri","Keterangan Pasien Tinggal Sendiri","Peralatan Medis","Keterangan Peralatan Medis",
            "Alat Bantu","Keterangan Memerlukan Alat Bantu","Perawatan Khusus","Keterangan Perawatan Khusus","Memenuhi Kebutuhan","Keterangan Memenuhi Kebutuhan",
            "Nyeri Kronis","Keterangan Nyeri Kronis","Edukasi Kesehatan","Keterangan Edukasi Kesehatan","Keterampilkan Khusus","Keterangan Keterampilkan Khusus",
            "Pasien/Keluarga","NIP","Nama Petugas"
        }){
            @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
    }
 
    private void handleWindowClosed(DlgCariPegawai pegawai, int index) {
        if (pegawai.getTable().getSelectedRow() != -1) {
            JTextField KdPetugas = getKdPetugasByIndex(index);  
            JTextField NmPetugas = getNmPetugasByIndex(index);  
            KdPetugas.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(), 0).toString());
            NmPetugas.setText(pegawai.getTable().getValueAt(pegawai.getTable().getSelectedRow(), 1).toString());
            KdPetugas.requestFocus();
        }
    }

    private JTextField getKdPetugasByIndex(int index) {
        switch (index) {
            case 0: return KdPetugasA1;
            case 1: return KdPetugasA2;
            
            case 2: return KdPetugasB1;
            case 3: return KdPetugasB2;
            case 4: return KdPetugasB3;
            case 5: return KdPetugasB4;
            case 6: return KdPetugasB5;
            case 7: return KdPetugasB6;
            case 8: return KdPetugasB7;
            case 9: return KdPetugasB8;
            case 10: return KdPetugasB9;
            case 11: return KdPetugasB10;
            case 12: return KdPetugasB11;
            case 13: return KdPetugasB12;
            
            case 14: return KdPetugasC1;
            case 15: return KdPetugasC2;
            case 16: return KdPetugasC3;
            case 17: return KdPetugasC4;
            case 18: return KdPetugasC5;
            case 19: return KdPetugasC6;
            case 20: return KdPetugasC7;
            case 21: return KdPetugasC8;
            case 22: return KdPetugasC9;

            default: return new JTextField();  
        }
    }

    private JTextField getNmPetugasByIndex(int index) {
        switch (index) {
            case 0: return NmPetugasA1;
            case 1: return NmPetugasA2;

            case 2: return NmPetugasB1;
            case 3: return NmPetugasB2;
            case 4: return NmPetugasB3;
            case 5: return NmPetugasB4;
            case 6: return NmPetugasB5;
            case 7: return NmPetugasB6;
            case 8: return NmPetugasB7;
            case 9: return NmPetugasB8;
            case 10: return NmPetugasB9;
            case 11: return NmPetugasB10;
            case 12: return NmPetugasB11;
            case 13: return NmPetugasB12;

            case 14: return NmPetugasC1;
            case 15: return NmPetugasC2;
            case 16: return NmPetugasC3;
            case 17: return NmPetugasC4;
            case 18: return NmPetugasC5;
            case 19: return NmPetugasC6;
            case 20: return NmPetugasC7;
            case 21: return NmPetugasC8;
            case 22: return NmPetugasC9;
 

            default: return new JTextField();  
        }
    }
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        internalFrame1 = new widget.InternalFrame();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnEdit = new widget.Button();
        BtnHapus = new widget.Button();
        BtnPrint = new widget.Button();
        BtnKeluar = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        jSeparator14 = new javax.swing.JSeparator();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        jLabel8 = new widget.Label();
        TglLahir = new widget.TextBox();
        Jk = new widget.TextBox();
        jLabel10 = new widget.Label();
        jLabel11 = new widget.Label();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel53 = new widget.Label();
        jLabel56 = new widget.Label();
        jLabel58 = new widget.Label();
        jLabel59 = new widget.Label();
        jLabel60 = new widget.Label();
        jLabel61 = new widget.Label();
        jLabel62 = new widget.Label();
        jLabel63 = new widget.Label();
        jLabel64 = new widget.Label();
        jLabel65 = new widget.Label();
        jLabel66 = new widget.Label();
        jLabel67 = new widget.Label();
        jLabel68 = new widget.Label();
        jLabel69 = new widget.Label();
        jLabel70 = new widget.Label();
        jLabel71 = new widget.Label();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        label16 = new widget.Label();
        KdPetugasA1 = new widget.TextBox();
        NmPetugasA1 = new widget.TextBox();
        BtnPetugasA1 = new widget.Button();
        TglA1 = new widget.Tanggal();
        label13 = new widget.Label();
        label17 = new widget.Label();
        KdPetugasA2 = new widget.TextBox();
        NmPetugasA2 = new widget.TextBox();
        BtnPetugasA2 = new widget.Button();
        TglA2 = new widget.Tanggal();
        label14 = new widget.Label();
        A2 = new javax.swing.JCheckBox();
        A1 = new javax.swing.JCheckBox();
        label18 = new widget.Label();
        KdPetugasB1 = new widget.TextBox();
        NmPetugasB1 = new widget.TextBox();
        BtnPetugasB1 = new widget.Button();
        TglB1 = new widget.Tanggal();
        label15 = new widget.Label();
        B1 = new javax.swing.JCheckBox();
        label19 = new widget.Label();
        KdPetugasB2 = new widget.TextBox();
        NmPetugasB2 = new widget.TextBox();
        BtnPetugasB2 = new widget.Button();
        TglB2 = new widget.Tanggal();
        label20 = new widget.Label();
        B2 = new javax.swing.JCheckBox();
        label21 = new widget.Label();
        KdPetugasB3 = new widget.TextBox();
        NmPetugasB3 = new widget.TextBox();
        BtnPetugasB3 = new widget.Button();
        TglB3 = new widget.Tanggal();
        label22 = new widget.Label();
        B3 = new javax.swing.JCheckBox();
        label23 = new widget.Label();
        KdPetugasB4 = new widget.TextBox();
        NmPetugasB4 = new widget.TextBox();
        BtnPetugasB4 = new widget.Button();
        TglB4 = new widget.Tanggal();
        label24 = new widget.Label();
        B4 = new javax.swing.JCheckBox();
        label25 = new widget.Label();
        KdPetugasB5 = new widget.TextBox();
        NmPetugasB5 = new widget.TextBox();
        BtnPetugasB5 = new widget.Button();
        TglB5 = new widget.Tanggal();
        label26 = new widget.Label();
        B5 = new javax.swing.JCheckBox();
        label27 = new widget.Label();
        KdPetugasB6 = new widget.TextBox();
        NmPetugasB6 = new widget.TextBox();
        BtnPetugasB6 = new widget.Button();
        TglB6 = new widget.Tanggal();
        label28 = new widget.Label();
        B6 = new javax.swing.JCheckBox();
        label29 = new widget.Label();
        KdPetugasB7 = new widget.TextBox();
        NmPetugasB7 = new widget.TextBox();
        BtnPetugasB7 = new widget.Button();
        TglB7 = new widget.Tanggal();
        label30 = new widget.Label();
        B7 = new javax.swing.JCheckBox();
        label31 = new widget.Label();
        KdPetugasB8 = new widget.TextBox();
        NmPetugasB8 = new widget.TextBox();
        BtnPetugasB8 = new widget.Button();
        TglB8 = new widget.Tanggal();
        label32 = new widget.Label();
        B8 = new javax.swing.JCheckBox();
        label33 = new widget.Label();
        KdPetugasB9 = new widget.TextBox();
        NmPetugasB9 = new widget.TextBox();
        BtnPetugasB9 = new widget.Button();
        TglB9 = new widget.Tanggal();
        label34 = new widget.Label();
        B9 = new javax.swing.JCheckBox();
        label35 = new widget.Label();
        KdPetugasB10 = new widget.TextBox();
        NmPetugasB10 = new widget.TextBox();
        BtnPetugasB10 = new widget.Button();
        TglB10 = new widget.Tanggal();
        label36 = new widget.Label();
        B10 = new javax.swing.JCheckBox();
        label37 = new widget.Label();
        KdPetugasB11 = new widget.TextBox();
        NmPetugasB11 = new widget.TextBox();
        BtnPetugasB11 = new widget.Button();
        TglB11 = new widget.Tanggal();
        label38 = new widget.Label();
        B11 = new javax.swing.JCheckBox();
        label39 = new widget.Label();
        KdPetugasB12 = new widget.TextBox();
        NmPetugasB12 = new widget.TextBox();
        BtnPetugasB12 = new widget.Button();
        TglB12 = new widget.Tanggal();
        label40 = new widget.Label();
        B12 = new javax.swing.JCheckBox();
        jLabel72 = new widget.Label();
        jLabel73 = new widget.Label();
        jLabel74 = new widget.Label();
        jLabel75 = new widget.Label();
        jLabel76 = new widget.Label();
        jLabel77 = new widget.Label();
        jLabel78 = new widget.Label();
        jLabel79 = new widget.Label();
        jLabel80 = new widget.Label();
        jLabel81 = new widget.Label();
        label41 = new widget.Label();
        KdPetugasC1 = new widget.TextBox();
        NmPetugasC1 = new widget.TextBox();
        BtnPetugasC1 = new widget.Button();
        TglC1 = new widget.Tanggal();
        label42 = new widget.Label();
        C1 = new javax.swing.JCheckBox();
        label43 = new widget.Label();
        KdPetugasC2 = new widget.TextBox();
        NmPetugasC2 = new widget.TextBox();
        BtnPetugasC2 = new widget.Button();
        TglC2 = new widget.Tanggal();
        label44 = new widget.Label();
        C2 = new javax.swing.JCheckBox();
        label45 = new widget.Label();
        KdPetugasC3 = new widget.TextBox();
        NmPetugasC3 = new widget.TextBox();
        BtnPetugasC3 = new widget.Button();
        TglC3 = new widget.Tanggal();
        label46 = new widget.Label();
        C3 = new javax.swing.JCheckBox();
        label47 = new widget.Label();
        KdPetugasC4 = new widget.TextBox();
        NmPetugasC4 = new widget.TextBox();
        BtnPetugasC4 = new widget.Button();
        TglC4 = new widget.Tanggal();
        label48 = new widget.Label();
        C4 = new javax.swing.JCheckBox();
        label49 = new widget.Label();
        KdPetugasC5 = new widget.TextBox();
        NmPetugasC5 = new widget.TextBox();
        BtnPetugasC5 = new widget.Button();
        TglC5 = new widget.Tanggal();
        label50 = new widget.Label();
        C5 = new javax.swing.JCheckBox();
        label51 = new widget.Label();
        KdPetugasC6 = new widget.TextBox();
        NmPetugasC6 = new widget.TextBox();
        BtnPetugasC6 = new widget.Button();
        TglC6 = new widget.Tanggal();
        label52 = new widget.Label();
        C6 = new javax.swing.JCheckBox();
        label53 = new widget.Label();
        KdPetugasC7 = new widget.TextBox();
        NmPetugasC7 = new widget.TextBox();
        BtnPetugasC7 = new widget.Button();
        TglC7 = new widget.Tanggal();
        label54 = new widget.Label();
        C7 = new javax.swing.JCheckBox();
        label55 = new widget.Label();
        KdPetugasC8 = new widget.TextBox();
        NmPetugasC8 = new widget.TextBox();
        BtnPetugasC8 = new widget.Button();
        TglC8 = new widget.Tanggal();
        label56 = new widget.Label();
        C8 = new javax.swing.JCheckBox();
        label57 = new widget.Label();
        KdPetugasC9 = new widget.TextBox();
        NmPetugasC9 = new widget.TextBox();
        BtnPetugasC9 = new widget.Button();
        TglC9 = new widget.Tanggal();
        label58 = new widget.Label();
        C9 = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Checklist Discharge Planning ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        jPanel3.setMinimumSize(new java.awt.Dimension(557, 25));
        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 50));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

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

        BtnEdit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/inventaris.png"))); // NOI18N
        BtnEdit.setMnemonic('G');
        BtnEdit.setText("Perawat PJ");
        BtnEdit.setToolTipText("Alt+G");
        BtnEdit.setName("BtnEdit"); // NOI18N
        BtnEdit.setPreferredSize(new java.awt.Dimension(120, 30));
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
        panelGlass8.add(BtnPrint);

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

        jPanel3.add(panelGlass8, java.awt.BorderLayout.PAGE_END);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 500));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 1200));

        FormInput.setBackground(new java.awt.Color(255, 255, 255));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 1400));
        FormInput.setLayout(null);

        jSeparator14.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator14.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator14.setName("jSeparator14"); // NOI18N
        FormInput.add(jSeparator14);
        jSeparator14.setBounds(0, 861, 880, 0);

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

        jSeparator1.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator1.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator1.setName("jSeparator1"); // NOI18N
        FormInput.add(jSeparator1);
        jSeparator1.setBounds(0, 51, 880, 2);

        jLabel53.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel53.setText("1. Pemberian informasi tentang hasil pengkajian medis, diagnosis, tatalaksana dan prognosis pasien.");
        jLabel53.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel53.setName("jLabel53"); // NOI18N
        FormInput.add(jLabel53);
        jLabel53.setBounds(30, 80, 620, 23);

        jLabel56.setForeground(new java.awt.Color(255, 51, 51));
        jLabel56.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel56.setText("A.Discharge Planning Di Awal Masuk Rumah Sakit : (dilakukan sebelum masuk rawat inap di IGD - Poliklinik)");
        jLabel56.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel56.setName("jLabel56"); // NOI18N
        FormInput.add(jLabel56);
        jLabel56.setBounds(20, 60, 700, 23);

        jLabel58.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel58.setText("2. Informasikan dan didiskusikan dengan pasien tentang penatalaksanaan lanjut yang akan diterima pasien");
        jLabel58.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel58.setName("jLabel58"); // NOI18N
        FormInput.add(jLabel58);
        jLabel58.setBounds(30, 140, 620, 15);

        jLabel59.setForeground(new java.awt.Color(255, 51, 51));
        jLabel59.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel59.setText("B.Discharge Planning Di Ruang RawatInap : (dilakukan 24 jam setelah masuk rawat inap)");
        jLabel59.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel59.setName("jLabel59"); // NOI18N
        FormInput.add(jLabel59);
        jLabel59.setBounds(20, 210, 700, 23);

        jLabel60.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel60.setText("1. Pemberian informasi tentang hasil pengkajian medis, diagnosis, tatalaksana, prognosis dan rencana pemulangan pasien.");
        jLabel60.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel60.setName("jLabel60"); // NOI18N
        FormInput.add(jLabel60);
        jLabel60.setBounds(30, 240, 720, 15);

        jLabel61.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel61.setText("2. Rencana pemulangan pasien didiskusikan dengan keluarga/Penanggungjawab perawatan pasien dirumah.");
        jLabel61.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel61.setName("jLabel61"); // NOI18N
        FormInput.add(jLabel61);
        jLabel61.setBounds(30, 290, 660, 20);

        jLabel62.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel62.setText("4. Tanda dan gejala yang perlu di laporkan");
        jLabel62.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel62.setName("jLabel62"); // NOI18N
        FormInput.add(jLabel62);
        jLabel62.setBounds(30, 396, 590, 20);

        jLabel63.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel63.setText("3. Perkiraan tanggal rencana pemulangan pasien");
        jLabel63.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel63.setName("jLabel63"); // NOI18N
        FormInput.add(jLabel63);
        jLabel63.setBounds(30, 350, 610, 14);

        jLabel64.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel64.setText("8. Pemberian leflet edukasi kesehatan");
        jLabel64.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel64.setName("jLabel64"); // NOI18N
        FormInput.add(jLabel64);
        jLabel64.setBounds(30, 600, 590, 15);

        jLabel65.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel65.setText("7. Pemberian edukasi kesehatan sesuai dengan diagnosis");
        jLabel65.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel65.setName("jLabel65"); // NOI18N
        FormInput.add(jLabel65);
        jLabel65.setBounds(30, 550, 610, 20);

        jLabel66.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel66.setText("6. Pemberian nomor telefon yang bisa di hubungi saat pasien membutuhkan bantuan");
        jLabel66.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel66.setName("jLabel66"); // NOI18N
        FormInput.add(jLabel66);
        jLabel66.setBounds(30, 500, 590, 15);

        jLabel67.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel67.setText("5. Tindakan/pengobatan yang dapat dilakukan sebelum ke rumah sakit");
        jLabel67.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel67.setName("jLabel67"); // NOI18N
        FormInput.add(jLabel67);
        jLabel67.setBounds(30, 450, 610, 15);

        jLabel68.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel68.setText("12. Pemberian edukasi tentang perawatan obat-obatan");
        jLabel68.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel68.setName("jLabel68"); // NOI18N
        FormInput.add(jLabel68);
        jLabel68.setBounds(30, 800, 590, 10);

        jLabel69.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel69.setText("11. Pemberian edukasi tentang perawatan dirumah");
        jLabel69.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel69.setName("jLabel69"); // NOI18N
        FormInput.add(jLabel69);
        jLabel69.setBounds(30, 750, 610, 15);

        jLabel70.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel70.setText("10. Pemberian edukasi tentang nutrisi");
        jLabel70.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel70.setName("jLabel70"); // NOI18N
        FormInput.add(jLabel70);
        jLabel70.setBounds(30, 694, 590, 20);

        jLabel71.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel71.setText("9. Pemberian informasi pada pasien / penanggungjawab perawatan pasien dirumah tentang aktivitas pasien");
        jLabel71.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel71.setName("jLabel71"); // NOI18N
        FormInput.add(jLabel71);
        jLabel71.setBounds(30, 649, 610, 14);

        jSeparator4.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator4.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator4.setName("jSeparator4"); // NOI18N
        FormInput.add(jSeparator4);
        jSeparator4.setBounds(0, 852, 940, 2);

        jSeparator5.setBackground(new java.awt.Color(239, 244, 234));
        jSeparator5.setForeground(new java.awt.Color(239, 244, 234));
        jSeparator5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(239, 244, 234)));
        jSeparator5.setName("jSeparator5"); // NOI18N
        FormInput.add(jSeparator5);
        jSeparator5.setBounds(0, 190, 930, 2);

        label16.setText("Perawat/Petugas :");
        label16.setName("label16"); // NOI18N
        label16.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label16);
        label16.setBounds(40, 110, 100, 20);

        KdPetugasA1.setEditable(false);
        KdPetugasA1.setName("KdPetugasA1"); // NOI18N
        KdPetugasA1.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasA1);
        KdPetugasA1.setBounds(150, 110, 120, 20);

        NmPetugasA1.setEditable(false);
        NmPetugasA1.setName("NmPetugasA1"); // NOI18N
        NmPetugasA1.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasA1);
        NmPetugasA1.setBounds(280, 110, 190, 20);

        BtnPetugasA1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasA1.setMnemonic('2');
        BtnPetugasA1.setToolTipText("Alt+2");
        BtnPetugasA1.setEnabled(false);
        BtnPetugasA1.setName("BtnPetugasA1"); // NOI18N
        BtnPetugasA1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasA1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasA1ActionPerformed(evt);
            }
        });
        BtnPetugasA1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasA1KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasA1);
        BtnPetugasA1.setBounds(470, 110, 28, 20);

        TglA1.setForeground(new java.awt.Color(50, 70, 50));
        TglA1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglA1.setToolTipText("");
        TglA1.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglA1.setEnabled(false);
        TglA1.setName("TglA1"); // NOI18N
        TglA1.setOpaque(false);
        TglA1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglA1KeyPressed(evt);
            }
        });
        FormInput.add(TglA1);
        TglA1.setBounds(600, 110, 190, 23);

        label13.setText("Tanggal :");
        label13.setName("label13"); // NOI18N
        label13.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label13);
        label13.setBounds(520, 110, 70, 23);

        label17.setText("Perawat/Petugas :");
        label17.setName("label17"); // NOI18N
        label17.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label17);
        label17.setBounds(40, 160, 100, 20);

        KdPetugasA2.setEditable(false);
        KdPetugasA2.setName("KdPetugasA2"); // NOI18N
        KdPetugasA2.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasA2);
        KdPetugasA2.setBounds(150, 160, 120, 20);

        NmPetugasA2.setEditable(false);
        NmPetugasA2.setName("NmPetugasA2"); // NOI18N
        NmPetugasA2.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasA2);
        NmPetugasA2.setBounds(280, 160, 190, 20);

        BtnPetugasA2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasA2.setMnemonic('2');
        BtnPetugasA2.setToolTipText("Alt+2");
        BtnPetugasA2.setEnabled(false);
        BtnPetugasA2.setName("BtnPetugasA2"); // NOI18N
        BtnPetugasA2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasA2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasA2ActionPerformed(evt);
            }
        });
        BtnPetugasA2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasA2KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasA2);
        BtnPetugasA2.setBounds(470, 160, 28, 20);

        TglA2.setForeground(new java.awt.Color(50, 70, 50));
        TglA2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglA2.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglA2.setEnabled(false);
        TglA2.setName("TglA2"); // NOI18N
        TglA2.setOpaque(false);
        TglA2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglA2KeyPressed(evt);
            }
        });
        FormInput.add(TglA2);
        TglA2.setBounds(600, 160, 190, 23);

        label14.setText("Tanggal :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(520, 160, 70, 23);

        A2.setName("A2"); // NOI18N
        A2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                A2ActionPerformed(evt);
            }
        });
        FormInput.add(A2);
        A2.setBounds(810, 160, 20, 21);

        A1.setName("A1"); // NOI18N
        A1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                A1ActionPerformed(evt);
            }
        });
        FormInput.add(A1);
        A1.setBounds(810, 110, 20, 21);

        label18.setText("Perawat/Petugas :");
        label18.setName("label18"); // NOI18N
        label18.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label18);
        label18.setBounds(40, 260, 100, 20);

        KdPetugasB1.setEditable(false);
        KdPetugasB1.setName("KdPetugasB1"); // NOI18N
        KdPetugasB1.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB1);
        KdPetugasB1.setBounds(150, 260, 120, 20);

        NmPetugasB1.setEditable(false);
        NmPetugasB1.setName("NmPetugasB1"); // NOI18N
        NmPetugasB1.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB1);
        NmPetugasB1.setBounds(280, 260, 190, 20);

        BtnPetugasB1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB1.setMnemonic('2');
        BtnPetugasB1.setToolTipText("Alt+2");
        BtnPetugasB1.setEnabled(false);
        BtnPetugasB1.setName("BtnPetugasB1"); // NOI18N
        BtnPetugasB1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB1ActionPerformed(evt);
            }
        });
        BtnPetugasB1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB1KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB1);
        BtnPetugasB1.setBounds(470, 260, 28, 20);

        TglB1.setForeground(new java.awt.Color(50, 70, 50));
        TglB1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB1.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB1.setEnabled(false);
        TglB1.setName("TglB1"); // NOI18N
        TglB1.setOpaque(false);
        TglB1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB1KeyPressed(evt);
            }
        });
        FormInput.add(TglB1);
        TglB1.setBounds(600, 260, 190, 23);

        label15.setText("Tanggal :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label15);
        label15.setBounds(520, 260, 70, 23);

        B1.setName("B1"); // NOI18N
        B1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B1ActionPerformed(evt);
            }
        });
        FormInput.add(B1);
        B1.setBounds(810, 260, 20, 21);

        label19.setText("Perawat/Petugas :");
        label19.setName("label19"); // NOI18N
        label19.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label19);
        label19.setBounds(40, 320, 100, 20);

        KdPetugasB2.setEditable(false);
        KdPetugasB2.setName("KdPetugasB2"); // NOI18N
        KdPetugasB2.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB2);
        KdPetugasB2.setBounds(150, 320, 120, 20);

        NmPetugasB2.setEditable(false);
        NmPetugasB2.setName("NmPetugasB2"); // NOI18N
        NmPetugasB2.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB2);
        NmPetugasB2.setBounds(280, 320, 190, 20);

        BtnPetugasB2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB2.setMnemonic('2');
        BtnPetugasB2.setToolTipText("Alt+2");
        BtnPetugasB2.setEnabled(false);
        BtnPetugasB2.setName("BtnPetugasB2"); // NOI18N
        BtnPetugasB2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB2ActionPerformed(evt);
            }
        });
        BtnPetugasB2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB2KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB2);
        BtnPetugasB2.setBounds(470, 320, 28, 20);

        TglB2.setForeground(new java.awt.Color(50, 70, 50));
        TglB2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB2.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB2.setEnabled(false);
        TglB2.setName("TglB2"); // NOI18N
        TglB2.setOpaque(false);
        TglB2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB2KeyPressed(evt);
            }
        });
        FormInput.add(TglB2);
        TglB2.setBounds(600, 320, 190, 23);

        label20.setText("Tanggal :");
        label20.setName("label20"); // NOI18N
        label20.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label20);
        label20.setBounds(520, 320, 70, 23);

        B2.setName("B2"); // NOI18N
        B2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B2ActionPerformed(evt);
            }
        });
        FormInput.add(B2);
        B2.setBounds(810, 320, 20, 21);

        label21.setText("Perawat/Petugas :");
        label21.setName("label21"); // NOI18N
        label21.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label21);
        label21.setBounds(40, 370, 100, 20);

        KdPetugasB3.setEditable(false);
        KdPetugasB3.setName("KdPetugasB3"); // NOI18N
        KdPetugasB3.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB3);
        KdPetugasB3.setBounds(150, 370, 120, 20);

        NmPetugasB3.setEditable(false);
        NmPetugasB3.setName("NmPetugasB3"); // NOI18N
        NmPetugasB3.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB3);
        NmPetugasB3.setBounds(280, 370, 190, 20);

        BtnPetugasB3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB3.setMnemonic('2');
        BtnPetugasB3.setToolTipText("Alt+2");
        BtnPetugasB3.setEnabled(false);
        BtnPetugasB3.setName("BtnPetugasB3"); // NOI18N
        BtnPetugasB3.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB3ActionPerformed(evt);
            }
        });
        BtnPetugasB3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB3KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB3);
        BtnPetugasB3.setBounds(470, 370, 28, 20);

        TglB3.setForeground(new java.awt.Color(50, 70, 50));
        TglB3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB3.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB3.setEnabled(false);
        TglB3.setName("TglB3"); // NOI18N
        TglB3.setOpaque(false);
        TglB3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB3KeyPressed(evt);
            }
        });
        FormInput.add(TglB3);
        TglB3.setBounds(600, 370, 190, 23);

        label22.setText("Tanggal :");
        label22.setName("label22"); // NOI18N
        label22.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label22);
        label22.setBounds(520, 370, 70, 23);

        B3.setName("B3"); // NOI18N
        B3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B3ActionPerformed(evt);
            }
        });
        FormInput.add(B3);
        B3.setBounds(810, 370, 20, 21);

        label23.setText("Perawat/Petugas :");
        label23.setName("label23"); // NOI18N
        label23.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label23);
        label23.setBounds(40, 420, 100, 20);

        KdPetugasB4.setEditable(false);
        KdPetugasB4.setName("KdPetugasB4"); // NOI18N
        KdPetugasB4.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB4);
        KdPetugasB4.setBounds(150, 420, 120, 20);

        NmPetugasB4.setEditable(false);
        NmPetugasB4.setName("NmPetugasB4"); // NOI18N
        NmPetugasB4.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB4);
        NmPetugasB4.setBounds(280, 420, 190, 20);

        BtnPetugasB4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB4.setMnemonic('2');
        BtnPetugasB4.setToolTipText("Alt+2");
        BtnPetugasB4.setEnabled(false);
        BtnPetugasB4.setName("BtnPetugasB4"); // NOI18N
        BtnPetugasB4.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB4ActionPerformed(evt);
            }
        });
        BtnPetugasB4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB4KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB4);
        BtnPetugasB4.setBounds(470, 420, 28, 20);

        TglB4.setForeground(new java.awt.Color(50, 70, 50));
        TglB4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB4.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB4.setEnabled(false);
        TglB4.setName("TglB4"); // NOI18N
        TglB4.setOpaque(false);
        TglB4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB4KeyPressed(evt);
            }
        });
        FormInput.add(TglB4);
        TglB4.setBounds(600, 420, 190, 23);

        label24.setText("Tanggal :");
        label24.setName("label24"); // NOI18N
        label24.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label24);
        label24.setBounds(520, 420, 70, 23);

        B4.setName("B4"); // NOI18N
        B4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B4ActionPerformed(evt);
            }
        });
        FormInput.add(B4);
        B4.setBounds(810, 420, 20, 21);

        label25.setText("Perawat/Petugas :");
        label25.setName("label25"); // NOI18N
        label25.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label25);
        label25.setBounds(40, 470, 100, 20);

        KdPetugasB5.setEditable(false);
        KdPetugasB5.setName("KdPetugasB5"); // NOI18N
        KdPetugasB5.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB5);
        KdPetugasB5.setBounds(150, 470, 120, 20);

        NmPetugasB5.setEditable(false);
        NmPetugasB5.setName("NmPetugasB5"); // NOI18N
        NmPetugasB5.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB5);
        NmPetugasB5.setBounds(280, 470, 190, 20);

        BtnPetugasB5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB5.setMnemonic('2');
        BtnPetugasB5.setToolTipText("Alt+2");
        BtnPetugasB5.setEnabled(false);
        BtnPetugasB5.setName("BtnPetugasB5"); // NOI18N
        BtnPetugasB5.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB5ActionPerformed(evt);
            }
        });
        BtnPetugasB5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB5KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB5);
        BtnPetugasB5.setBounds(470, 470, 28, 20);

        TglB5.setForeground(new java.awt.Color(50, 70, 50));
        TglB5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB5.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB5.setEnabled(false);
        TglB5.setName("TglB5"); // NOI18N
        TglB5.setOpaque(false);
        TglB5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB5KeyPressed(evt);
            }
        });
        FormInput.add(TglB5);
        TglB5.setBounds(600, 470, 190, 23);

        label26.setText("Tanggal :");
        label26.setName("label26"); // NOI18N
        label26.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label26);
        label26.setBounds(520, 470, 70, 23);

        B5.setName("B5"); // NOI18N
        B5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B5ActionPerformed(evt);
            }
        });
        FormInput.add(B5);
        B5.setBounds(810, 470, 20, 21);

        label27.setText("Perawat/Petugas :");
        label27.setName("label27"); // NOI18N
        label27.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label27);
        label27.setBounds(40, 520, 100, 20);

        KdPetugasB6.setEditable(false);
        KdPetugasB6.setName("KdPetugasB6"); // NOI18N
        KdPetugasB6.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB6);
        KdPetugasB6.setBounds(150, 520, 120, 20);

        NmPetugasB6.setEditable(false);
        NmPetugasB6.setName("NmPetugasB6"); // NOI18N
        NmPetugasB6.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB6);
        NmPetugasB6.setBounds(280, 520, 190, 20);

        BtnPetugasB6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB6.setMnemonic('2');
        BtnPetugasB6.setToolTipText("Alt+2");
        BtnPetugasB6.setEnabled(false);
        BtnPetugasB6.setName("BtnPetugasB6"); // NOI18N
        BtnPetugasB6.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB6ActionPerformed(evt);
            }
        });
        BtnPetugasB6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB6KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB6);
        BtnPetugasB6.setBounds(470, 520, 28, 20);

        TglB6.setForeground(new java.awt.Color(50, 70, 50));
        TglB6.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB6.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB6.setEnabled(false);
        TglB6.setName("TglB6"); // NOI18N
        TglB6.setOpaque(false);
        TglB6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB6KeyPressed(evt);
            }
        });
        FormInput.add(TglB6);
        TglB6.setBounds(600, 520, 190, 23);

        label28.setText("Tanggal :");
        label28.setName("label28"); // NOI18N
        label28.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label28);
        label28.setBounds(520, 520, 70, 23);

        B6.setName("B6"); // NOI18N
        B6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B6ActionPerformed(evt);
            }
        });
        FormInput.add(B6);
        B6.setBounds(810, 520, 20, 21);

        label29.setText("Perawat/Petugas :");
        label29.setName("label29"); // NOI18N
        label29.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label29);
        label29.setBounds(40, 570, 100, 20);

        KdPetugasB7.setEditable(false);
        KdPetugasB7.setName("KdPetugasB7"); // NOI18N
        KdPetugasB7.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB7);
        KdPetugasB7.setBounds(150, 570, 120, 20);

        NmPetugasB7.setEditable(false);
        NmPetugasB7.setName("NmPetugasB7"); // NOI18N
        NmPetugasB7.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB7);
        NmPetugasB7.setBounds(280, 570, 190, 20);

        BtnPetugasB7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB7.setMnemonic('2');
        BtnPetugasB7.setToolTipText("Alt+2");
        BtnPetugasB7.setEnabled(false);
        BtnPetugasB7.setName("BtnPetugasB7"); // NOI18N
        BtnPetugasB7.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB7ActionPerformed(evt);
            }
        });
        BtnPetugasB7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB7KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB7);
        BtnPetugasB7.setBounds(470, 570, 28, 20);

        TglB7.setForeground(new java.awt.Color(50, 70, 50));
        TglB7.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB7.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB7.setEnabled(false);
        TglB7.setName("TglB7"); // NOI18N
        TglB7.setOpaque(false);
        TglB7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB7KeyPressed(evt);
            }
        });
        FormInput.add(TglB7);
        TglB7.setBounds(600, 570, 190, 23);

        label30.setText("Tanggal :");
        label30.setName("label30"); // NOI18N
        label30.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label30);
        label30.setBounds(520, 570, 70, 23);

        B7.setName("B7"); // NOI18N
        B7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B7ActionPerformed(evt);
            }
        });
        FormInput.add(B7);
        B7.setBounds(810, 570, 20, 21);

        label31.setText("Perawat/Petugas :");
        label31.setName("label31"); // NOI18N
        label31.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label31);
        label31.setBounds(40, 620, 100, 20);

        KdPetugasB8.setEditable(false);
        KdPetugasB8.setName("KdPetugasB8"); // NOI18N
        KdPetugasB8.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB8);
        KdPetugasB8.setBounds(150, 620, 120, 20);

        NmPetugasB8.setEditable(false);
        NmPetugasB8.setName("NmPetugasB8"); // NOI18N
        NmPetugasB8.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB8);
        NmPetugasB8.setBounds(280, 620, 190, 20);

        BtnPetugasB8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB8.setMnemonic('2');
        BtnPetugasB8.setToolTipText("Alt+2");
        BtnPetugasB8.setEnabled(false);
        BtnPetugasB8.setName("BtnPetugasB8"); // NOI18N
        BtnPetugasB8.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB8ActionPerformed(evt);
            }
        });
        BtnPetugasB8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB8KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB8);
        BtnPetugasB8.setBounds(470, 620, 28, 20);

        TglB8.setForeground(new java.awt.Color(50, 70, 50));
        TglB8.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB8.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB8.setEnabled(false);
        TglB8.setName("TglB8"); // NOI18N
        TglB8.setOpaque(false);
        TglB8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB8KeyPressed(evt);
            }
        });
        FormInput.add(TglB8);
        TglB8.setBounds(600, 620, 190, 23);

        label32.setText("Tanggal :");
        label32.setName("label32"); // NOI18N
        label32.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label32);
        label32.setBounds(520, 620, 70, 23);

        B8.setName("B8"); // NOI18N
        B8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B8ActionPerformed(evt);
            }
        });
        FormInput.add(B8);
        B8.setBounds(810, 620, 20, 21);

        label33.setText("Perawat/Petugas :");
        label33.setName("label33"); // NOI18N
        label33.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label33);
        label33.setBounds(40, 670, 100, 20);

        KdPetugasB9.setEditable(false);
        KdPetugasB9.setName("KdPetugasB9"); // NOI18N
        KdPetugasB9.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB9);
        KdPetugasB9.setBounds(150, 670, 120, 20);

        NmPetugasB9.setEditable(false);
        NmPetugasB9.setName("NmPetugasB9"); // NOI18N
        NmPetugasB9.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB9);
        NmPetugasB9.setBounds(280, 670, 190, 20);

        BtnPetugasB9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB9.setMnemonic('2');
        BtnPetugasB9.setToolTipText("Alt+2");
        BtnPetugasB9.setEnabled(false);
        BtnPetugasB9.setName("BtnPetugasB9"); // NOI18N
        BtnPetugasB9.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB9ActionPerformed(evt);
            }
        });
        BtnPetugasB9.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB9KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB9);
        BtnPetugasB9.setBounds(470, 670, 28, 20);

        TglB9.setForeground(new java.awt.Color(50, 70, 50));
        TglB9.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB9.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB9.setEnabled(false);
        TglB9.setName("TglB9"); // NOI18N
        TglB9.setOpaque(false);
        TglB9.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB9KeyPressed(evt);
            }
        });
        FormInput.add(TglB9);
        TglB9.setBounds(600, 670, 190, 23);

        label34.setText("Tanggal :");
        label34.setName("label34"); // NOI18N
        label34.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label34);
        label34.setBounds(520, 670, 70, 23);

        B9.setName("B9"); // NOI18N
        B9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B9ActionPerformed(evt);
            }
        });
        FormInput.add(B9);
        B9.setBounds(810, 670, 20, 21);

        label35.setText("Perawat/Petugas :");
        label35.setName("label35"); // NOI18N
        label35.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label35);
        label35.setBounds(40, 720, 100, 20);

        KdPetugasB10.setEditable(false);
        KdPetugasB10.setName("KdPetugasB10"); // NOI18N
        KdPetugasB10.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB10);
        KdPetugasB10.setBounds(150, 720, 120, 20);

        NmPetugasB10.setEditable(false);
        NmPetugasB10.setName("NmPetugasB10"); // NOI18N
        NmPetugasB10.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB10);
        NmPetugasB10.setBounds(280, 720, 190, 20);

        BtnPetugasB10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB10.setMnemonic('2');
        BtnPetugasB10.setToolTipText("Alt+2");
        BtnPetugasB10.setEnabled(false);
        BtnPetugasB10.setName("BtnPetugasB10"); // NOI18N
        BtnPetugasB10.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB10ActionPerformed(evt);
            }
        });
        BtnPetugasB10.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB10KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB10);
        BtnPetugasB10.setBounds(470, 720, 28, 20);

        TglB10.setForeground(new java.awt.Color(50, 70, 50));
        TglB10.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB10.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB10.setEnabled(false);
        TglB10.setName("TglB10"); // NOI18N
        TglB10.setOpaque(false);
        TglB10.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB10KeyPressed(evt);
            }
        });
        FormInput.add(TglB10);
        TglB10.setBounds(600, 720, 190, 23);

        label36.setText("Tanggal :");
        label36.setName("label36"); // NOI18N
        label36.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label36);
        label36.setBounds(520, 720, 70, 23);

        B10.setName("B10"); // NOI18N
        B10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B10ActionPerformed(evt);
            }
        });
        FormInput.add(B10);
        B10.setBounds(810, 720, 20, 21);

        label37.setText("Perawat/Petugas :");
        label37.setName("label37"); // NOI18N
        label37.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label37);
        label37.setBounds(40, 770, 100, 20);

        KdPetugasB11.setEditable(false);
        KdPetugasB11.setName("KdPetugasB11"); // NOI18N
        KdPetugasB11.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB11);
        KdPetugasB11.setBounds(150, 770, 120, 20);

        NmPetugasB11.setEditable(false);
        NmPetugasB11.setName("NmPetugasB11"); // NOI18N
        NmPetugasB11.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB11);
        NmPetugasB11.setBounds(280, 770, 190, 20);

        BtnPetugasB11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB11.setMnemonic('2');
        BtnPetugasB11.setToolTipText("Alt+2");
        BtnPetugasB11.setEnabled(false);
        BtnPetugasB11.setName("BtnPetugasB11"); // NOI18N
        BtnPetugasB11.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB11ActionPerformed(evt);
            }
        });
        BtnPetugasB11.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB11KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB11);
        BtnPetugasB11.setBounds(470, 770, 28, 20);

        TglB11.setForeground(new java.awt.Color(50, 70, 50));
        TglB11.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB11.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB11.setEnabled(false);
        TglB11.setName("TglB11"); // NOI18N
        TglB11.setOpaque(false);
        TglB11.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB11KeyPressed(evt);
            }
        });
        FormInput.add(TglB11);
        TglB11.setBounds(600, 770, 190, 23);

        label38.setText("Tanggal :");
        label38.setName("label38"); // NOI18N
        label38.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label38);
        label38.setBounds(520, 770, 70, 23);

        B11.setName("B11"); // NOI18N
        B11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B11ActionPerformed(evt);
            }
        });
        FormInput.add(B11);
        B11.setBounds(810, 770, 20, 21);

        label39.setText("Perawat/Petugas :");
        label39.setName("label39"); // NOI18N
        label39.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label39);
        label39.setBounds(40, 820, 100, 20);

        KdPetugasB12.setEditable(false);
        KdPetugasB12.setName("KdPetugasB12"); // NOI18N
        KdPetugasB12.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasB12);
        KdPetugasB12.setBounds(150, 820, 120, 20);

        NmPetugasB12.setEditable(false);
        NmPetugasB12.setName("NmPetugasB12"); // NOI18N
        NmPetugasB12.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasB12);
        NmPetugasB12.setBounds(280, 820, 190, 20);

        BtnPetugasB12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasB12.setMnemonic('2');
        BtnPetugasB12.setToolTipText("Alt+2");
        BtnPetugasB12.setEnabled(false);
        BtnPetugasB12.setName("BtnPetugasB12"); // NOI18N
        BtnPetugasB12.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasB12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasB12ActionPerformed(evt);
            }
        });
        BtnPetugasB12.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasB12KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasB12);
        BtnPetugasB12.setBounds(470, 820, 28, 20);

        TglB12.setForeground(new java.awt.Color(50, 70, 50));
        TglB12.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 11:08:37" }));
        TglB12.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglB12.setEnabled(false);
        TglB12.setName("TglB12"); // NOI18N
        TglB12.setOpaque(false);
        TglB12.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglB12KeyPressed(evt);
            }
        });
        FormInput.add(TglB12);
        TglB12.setBounds(600, 820, 190, 23);

        label40.setText("Tanggal :");
        label40.setName("label40"); // NOI18N
        label40.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label40);
        label40.setBounds(520, 820, 70, 23);

        B12.setName("B12"); // NOI18N
        B12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B12ActionPerformed(evt);
            }
        });
        FormInput.add(B12);
        B12.setBounds(810, 820, 20, 21);

        jLabel72.setForeground(new java.awt.Color(255, 51, 51));
        jLabel72.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel72.setText("C. Discharge Planning Sesaat mau pulang :");
        jLabel72.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel72.setName("jLabel72"); // NOI18N
        FormInput.add(jLabel72);
        jLabel72.setBounds(20, 860, 700, 23);

        jLabel73.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel73.setText("1. Tempat perawatan selanjutnya setelah pulang.");
        jLabel73.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel73.setName("jLabel73"); // NOI18N
        FormInput.add(jLabel73);
        jLabel73.setBounds(30, 890, 720, 15);

        jLabel74.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel74.setText("2. Obat untuk dirumah.");
        jLabel74.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel74.setName("jLabel74"); // NOI18N
        FormInput.add(jLabel74);
        jLabel74.setBounds(30, 940, 660, 20);

        jLabel75.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel75.setText("4. Rencana kontrol");
        jLabel75.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel75.setName("jLabel75"); // NOI18N
        FormInput.add(jLabel75);
        jLabel75.setBounds(30, 1040, 590, 20);

        jLabel76.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel76.setText("3. Alat bantu / peralatan kesehatan untuk dirumah.");
        jLabel76.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel76.setName("jLabel76"); // NOI18N
        FormInput.add(jLabel76);
        jLabel76.setBounds(30, 1000, 610, 14);

        jLabel77.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel77.setText("8. Kelengkapan Administrasi");
        jLabel77.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel77.setName("jLabel77"); // NOI18N
        FormInput.add(jLabel77);
        jLabel77.setBounds(30, 1250, 590, 15);

        jLabel78.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel78.setText("7. Alat transportasi yang di gunakan untuk pulang: Ambulan / mobil pribadi/ kendaraan umum");
        jLabel78.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel78.setName("jLabel78"); // NOI18N
        FormInput.add(jLabel78);
        jLabel78.setBounds(30, 1200, 610, 15);

        jLabel79.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel79.setText("6. Format ringkasan keperawatan yang sudah terisi ");
        jLabel79.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel79.setName("jLabel79"); // NOI18N
        FormInput.add(jLabel79);
        jLabel79.setBounds(30, 1150, 590, 15);

        jLabel80.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel80.setText("5. Format ringkasan pulang / resume medis yang sudah terisi");
        jLabel80.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel80.setName("jLabel80"); // NOI18N
        FormInput.add(jLabel80);
        jLabel80.setBounds(30, 1100, 610, 15);

        jLabel81.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel81.setText("9. Format kuesioner kepuasan pelanggan dan kritik saran");
        jLabel81.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel81.setName("jLabel81"); // NOI18N
        FormInput.add(jLabel81);
        jLabel81.setBounds(30, 1300, 610, 14);

        label41.setText("Perawat/Petugas :");
        label41.setName("label41"); // NOI18N
        label41.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label41);
        label41.setBounds(40, 910, 100, 20);

        KdPetugasC1.setEditable(false);
        KdPetugasC1.setName("KdPetugasC1"); // NOI18N
        KdPetugasC1.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasC1);
        KdPetugasC1.setBounds(150, 910, 120, 20);

        NmPetugasC1.setEditable(false);
        NmPetugasC1.setName("NmPetugasC1"); // NOI18N
        NmPetugasC1.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasC1);
        NmPetugasC1.setBounds(280, 910, 190, 20);

        BtnPetugasC1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasC1.setMnemonic('2');
        BtnPetugasC1.setToolTipText("Alt+2");
        BtnPetugasC1.setEnabled(false);
        BtnPetugasC1.setName("BtnPetugasC1"); // NOI18N
        BtnPetugasC1.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasC1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasC1ActionPerformed(evt);
            }
        });
        BtnPetugasC1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasC1KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasC1);
        BtnPetugasC1.setBounds(470, 910, 28, 20);

        TglC1.setForeground(new java.awt.Color(50, 70, 50));
        TglC1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 14:20:03" }));
        TglC1.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglC1.setEnabled(false);
        TglC1.setName("TglC1"); // NOI18N
        TglC1.setOpaque(false);
        TglC1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglC1KeyPressed(evt);
            }
        });
        FormInput.add(TglC1);
        TglC1.setBounds(600, 910, 190, 23);

        label42.setText("Tanggal :");
        label42.setName("label42"); // NOI18N
        label42.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label42);
        label42.setBounds(520, 910, 70, 23);

        C1.setName("C1"); // NOI18N
        C1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                C1ActionPerformed(evt);
            }
        });
        FormInput.add(C1);
        C1.setBounds(810, 910, 20, 21);

        label43.setText("Perawat/Petugas :");
        label43.setName("label43"); // NOI18N
        label43.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label43);
        label43.setBounds(40, 970, 100, 20);

        KdPetugasC2.setEditable(false);
        KdPetugasC2.setName("KdPetugasC2"); // NOI18N
        KdPetugasC2.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasC2);
        KdPetugasC2.setBounds(150, 970, 120, 20);

        NmPetugasC2.setEditable(false);
        NmPetugasC2.setName("NmPetugasC2"); // NOI18N
        NmPetugasC2.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasC2);
        NmPetugasC2.setBounds(280, 970, 190, 20);

        BtnPetugasC2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasC2.setMnemonic('2');
        BtnPetugasC2.setToolTipText("Alt+2");
        BtnPetugasC2.setEnabled(false);
        BtnPetugasC2.setName("BtnPetugasC2"); // NOI18N
        BtnPetugasC2.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasC2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasC2ActionPerformed(evt);
            }
        });
        BtnPetugasC2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasC2KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasC2);
        BtnPetugasC2.setBounds(470, 970, 28, 20);

        TglC2.setForeground(new java.awt.Color(50, 70, 50));
        TglC2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 14:20:03" }));
        TglC2.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglC2.setEnabled(false);
        TglC2.setName("TglC2"); // NOI18N
        TglC2.setOpaque(false);
        TglC2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglC2KeyPressed(evt);
            }
        });
        FormInput.add(TglC2);
        TglC2.setBounds(600, 970, 190, 23);

        label44.setText("Tanggal :");
        label44.setName("label44"); // NOI18N
        label44.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label44);
        label44.setBounds(520, 970, 70, 23);

        C2.setName("C2"); // NOI18N
        C2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                C2ActionPerformed(evt);
            }
        });
        FormInput.add(C2);
        C2.setBounds(810, 970, 20, 21);

        label45.setText("Perawat/Petugas :");
        label45.setName("label45"); // NOI18N
        label45.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label45);
        label45.setBounds(40, 1020, 100, 20);

        KdPetugasC3.setEditable(false);
        KdPetugasC3.setName("KdPetugasC3"); // NOI18N
        KdPetugasC3.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasC3);
        KdPetugasC3.setBounds(150, 1020, 120, 20);

        NmPetugasC3.setEditable(false);
        NmPetugasC3.setName("NmPetugasC3"); // NOI18N
        NmPetugasC3.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasC3);
        NmPetugasC3.setBounds(280, 1020, 190, 20);

        BtnPetugasC3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasC3.setMnemonic('2');
        BtnPetugasC3.setToolTipText("Alt+2");
        BtnPetugasC3.setEnabled(false);
        BtnPetugasC3.setName("BtnPetugasC3"); // NOI18N
        BtnPetugasC3.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasC3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasC3ActionPerformed(evt);
            }
        });
        BtnPetugasC3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasC3KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasC3);
        BtnPetugasC3.setBounds(470, 1020, 28, 20);

        TglC3.setForeground(new java.awt.Color(50, 70, 50));
        TglC3.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 14:20:03" }));
        TglC3.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglC3.setEnabled(false);
        TglC3.setName("TglC3"); // NOI18N
        TglC3.setOpaque(false);
        TglC3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglC3KeyPressed(evt);
            }
        });
        FormInput.add(TglC3);
        TglC3.setBounds(600, 1020, 190, 23);

        label46.setText("Tanggal :");
        label46.setName("label46"); // NOI18N
        label46.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label46);
        label46.setBounds(520, 1020, 70, 23);

        C3.setName("C3"); // NOI18N
        C3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                C3ActionPerformed(evt);
            }
        });
        FormInput.add(C3);
        C3.setBounds(810, 1020, 20, 21);

        label47.setText("Perawat/Petugas :");
        label47.setName("label47"); // NOI18N
        label47.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label47);
        label47.setBounds(40, 1070, 100, 20);

        KdPetugasC4.setEditable(false);
        KdPetugasC4.setName("KdPetugasC4"); // NOI18N
        KdPetugasC4.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasC4);
        KdPetugasC4.setBounds(150, 1070, 120, 20);

        NmPetugasC4.setEditable(false);
        NmPetugasC4.setName("NmPetugasC4"); // NOI18N
        NmPetugasC4.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasC4);
        NmPetugasC4.setBounds(280, 1070, 190, 20);

        BtnPetugasC4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasC4.setMnemonic('2');
        BtnPetugasC4.setToolTipText("Alt+2");
        BtnPetugasC4.setEnabled(false);
        BtnPetugasC4.setName("BtnPetugasC4"); // NOI18N
        BtnPetugasC4.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasC4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasC4ActionPerformed(evt);
            }
        });
        BtnPetugasC4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasC4KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasC4);
        BtnPetugasC4.setBounds(470, 1070, 28, 20);

        TglC4.setForeground(new java.awt.Color(50, 70, 50));
        TglC4.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 14:20:03" }));
        TglC4.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglC4.setEnabled(false);
        TglC4.setName("TglC4"); // NOI18N
        TglC4.setOpaque(false);
        TglC4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglC4KeyPressed(evt);
            }
        });
        FormInput.add(TglC4);
        TglC4.setBounds(600, 1070, 190, 23);

        label48.setText("Tanggal :");
        label48.setName("label48"); // NOI18N
        label48.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label48);
        label48.setBounds(520, 1070, 70, 23);

        C4.setName("C4"); // NOI18N
        C4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                C4ActionPerformed(evt);
            }
        });
        FormInput.add(C4);
        C4.setBounds(810, 1070, 20, 21);

        label49.setText("Perawat/Petugas :");
        label49.setName("label49"); // NOI18N
        label49.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label49);
        label49.setBounds(40, 1120, 100, 20);

        KdPetugasC5.setEditable(false);
        KdPetugasC5.setName("KdPetugasC5"); // NOI18N
        KdPetugasC5.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasC5);
        KdPetugasC5.setBounds(150, 1120, 120, 20);

        NmPetugasC5.setEditable(false);
        NmPetugasC5.setName("NmPetugasC5"); // NOI18N
        NmPetugasC5.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasC5);
        NmPetugasC5.setBounds(280, 1120, 190, 20);

        BtnPetugasC5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasC5.setMnemonic('2');
        BtnPetugasC5.setToolTipText("Alt+2");
        BtnPetugasC5.setEnabled(false);
        BtnPetugasC5.setName("BtnPetugasC5"); // NOI18N
        BtnPetugasC5.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasC5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasC5ActionPerformed(evt);
            }
        });
        BtnPetugasC5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasC5KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasC5);
        BtnPetugasC5.setBounds(470, 1120, 28, 20);

        TglC5.setForeground(new java.awt.Color(50, 70, 50));
        TglC5.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 14:20:03" }));
        TglC5.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglC5.setEnabled(false);
        TglC5.setName("TglC5"); // NOI18N
        TglC5.setOpaque(false);
        TglC5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TglC5ActionPerformed(evt);
            }
        });
        TglC5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglC5KeyPressed(evt);
            }
        });
        FormInput.add(TglC5);
        TglC5.setBounds(600, 1120, 190, 23);

        label50.setText("Tanggal :");
        label50.setName("label50"); // NOI18N
        label50.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label50);
        label50.setBounds(520, 1120, 70, 23);

        C5.setName("C5"); // NOI18N
        C5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                C5ActionPerformed(evt);
            }
        });
        FormInput.add(C5);
        C5.setBounds(810, 1120, 20, 21);

        label51.setText("Perawat/Petugas :");
        label51.setName("label51"); // NOI18N
        label51.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label51);
        label51.setBounds(40, 1170, 100, 20);

        KdPetugasC6.setEditable(false);
        KdPetugasC6.setName("KdPetugasC6"); // NOI18N
        KdPetugasC6.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasC6);
        KdPetugasC6.setBounds(150, 1170, 120, 20);

        NmPetugasC6.setEditable(false);
        NmPetugasC6.setName("NmPetugasC6"); // NOI18N
        NmPetugasC6.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasC6);
        NmPetugasC6.setBounds(280, 1170, 190, 20);

        BtnPetugasC6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasC6.setMnemonic('2');
        BtnPetugasC6.setToolTipText("Alt+2");
        BtnPetugasC6.setEnabled(false);
        BtnPetugasC6.setName("BtnPetugasC6"); // NOI18N
        BtnPetugasC6.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasC6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasC6ActionPerformed(evt);
            }
        });
        BtnPetugasC6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasC6KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasC6);
        BtnPetugasC6.setBounds(470, 1170, 28, 20);

        TglC6.setForeground(new java.awt.Color(50, 70, 50));
        TglC6.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 14:20:03" }));
        TglC6.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglC6.setEnabled(false);
        TglC6.setName("TglC6"); // NOI18N
        TglC6.setOpaque(false);
        TglC6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglC6KeyPressed(evt);
            }
        });
        FormInput.add(TglC6);
        TglC6.setBounds(600, 1170, 190, 23);

        label52.setText("Tanggal :");
        label52.setName("label52"); // NOI18N
        label52.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label52);
        label52.setBounds(520, 1170, 70, 23);

        C6.setName("C6"); // NOI18N
        C6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                C6ActionPerformed(evt);
            }
        });
        FormInput.add(C6);
        C6.setBounds(810, 1170, 20, 21);

        label53.setText("Perawat/Petugas :");
        label53.setName("label53"); // NOI18N
        label53.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label53);
        label53.setBounds(40, 1220, 100, 20);

        KdPetugasC7.setEditable(false);
        KdPetugasC7.setName("KdPetugasC7"); // NOI18N
        KdPetugasC7.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasC7);
        KdPetugasC7.setBounds(150, 1220, 120, 20);

        NmPetugasC7.setEditable(false);
        NmPetugasC7.setName("NmPetugasC7"); // NOI18N
        NmPetugasC7.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasC7);
        NmPetugasC7.setBounds(280, 1220, 190, 20);

        BtnPetugasC7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasC7.setMnemonic('2');
        BtnPetugasC7.setToolTipText("Alt+2");
        BtnPetugasC7.setEnabled(false);
        BtnPetugasC7.setName("BtnPetugasC7"); // NOI18N
        BtnPetugasC7.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasC7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasC7ActionPerformed(evt);
            }
        });
        BtnPetugasC7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasC7KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasC7);
        BtnPetugasC7.setBounds(470, 1220, 28, 20);

        TglC7.setForeground(new java.awt.Color(50, 70, 50));
        TglC7.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 14:20:03" }));
        TglC7.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglC7.setEnabled(false);
        TglC7.setName("TglC7"); // NOI18N
        TglC7.setOpaque(false);
        TglC7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglC7KeyPressed(evt);
            }
        });
        FormInput.add(TglC7);
        TglC7.setBounds(600, 1220, 190, 23);

        label54.setText("Tanggal :");
        label54.setName("label54"); // NOI18N
        label54.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label54);
        label54.setBounds(520, 1220, 70, 23);

        C7.setName("C7"); // NOI18N
        C7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                C7ActionPerformed(evt);
            }
        });
        FormInput.add(C7);
        C7.setBounds(810, 1220, 20, 21);

        label55.setText("Perawat/Petugas :");
        label55.setName("label55"); // NOI18N
        label55.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label55);
        label55.setBounds(40, 1270, 100, 20);

        KdPetugasC8.setEditable(false);
        KdPetugasC8.setName("KdPetugasC8"); // NOI18N
        KdPetugasC8.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasC8);
        KdPetugasC8.setBounds(150, 1270, 120, 20);

        NmPetugasC8.setEditable(false);
        NmPetugasC8.setName("NmPetugasC8"); // NOI18N
        NmPetugasC8.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasC8);
        NmPetugasC8.setBounds(280, 1270, 190, 20);

        BtnPetugasC8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasC8.setMnemonic('2');
        BtnPetugasC8.setToolTipText("Alt+2");
        BtnPetugasC8.setEnabled(false);
        BtnPetugasC8.setName("BtnPetugasC8"); // NOI18N
        BtnPetugasC8.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasC8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasC8ActionPerformed(evt);
            }
        });
        BtnPetugasC8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasC8KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasC8);
        BtnPetugasC8.setBounds(470, 1270, 28, 20);

        TglC8.setForeground(new java.awt.Color(50, 70, 50));
        TglC8.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 14:20:03" }));
        TglC8.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglC8.setEnabled(false);
        TglC8.setName("TglC8"); // NOI18N
        TglC8.setOpaque(false);
        TglC8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglC8KeyPressed(evt);
            }
        });
        FormInput.add(TglC8);
        TglC8.setBounds(600, 1270, 190, 23);

        label56.setText("Tanggal :");
        label56.setName("label56"); // NOI18N
        label56.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label56);
        label56.setBounds(520, 1270, 70, 23);

        C8.setName("C8"); // NOI18N
        C8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                C8ActionPerformed(evt);
            }
        });
        FormInput.add(C8);
        C8.setBounds(810, 1270, 20, 21);

        label57.setText("Perawat/Petugas :");
        label57.setName("label57"); // NOI18N
        label57.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label57);
        label57.setBounds(40, 1320, 100, 20);

        KdPetugasC9.setEditable(false);
        KdPetugasC9.setName("KdPetugasC9"); // NOI18N
        KdPetugasC9.setPreferredSize(new java.awt.Dimension(80, 23));
        FormInput.add(KdPetugasC9);
        KdPetugasC9.setBounds(150, 1320, 120, 20);

        NmPetugasC9.setEditable(false);
        NmPetugasC9.setName("NmPetugasC9"); // NOI18N
        NmPetugasC9.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NmPetugasC9);
        NmPetugasC9.setBounds(280, 1320, 190, 20);

        BtnPetugasC9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugasC9.setMnemonic('2');
        BtnPetugasC9.setToolTipText("Alt+2");
        BtnPetugasC9.setEnabled(false);
        BtnPetugasC9.setName("BtnPetugasC9"); // NOI18N
        BtnPetugasC9.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugasC9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasC9ActionPerformed(evt);
            }
        });
        BtnPetugasC9.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasC9KeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugasC9);
        BtnPetugasC9.setBounds(470, 1320, 28, 20);

        TglC9.setForeground(new java.awt.Color(50, 70, 50));
        TglC9.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "08-01-2025 14:20:03" }));
        TglC9.setDisplayFormat("dd-MM-yyyy HH:mm:ss");
        TglC9.setEnabled(false);
        TglC9.setName("TglC9"); // NOI18N
        TglC9.setOpaque(false);
        TglC9.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TglC9KeyPressed(evt);
            }
        });
        FormInput.add(TglC9);
        TglC9.setBounds(600, 1320, 190, 23);

        label58.setText("Tanggal :");
        label58.setName("label58"); // NOI18N
        label58.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label58);
        label58.setBounds(520, 1320, 70, 23);

        C9.setName("C9"); // NOI18N
        C9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                C9ActionPerformed(evt);
            }
        });
        FormInput.add(C9);
        C9.setBounds(810, 1320, 20, 21);

        scrollInput.setViewportView(FormInput);

        PanelInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

        getContentPane().add(internalFrame1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRM.getText().trim().equals("") || TNoRw.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else if (A1.isSelected() == true && KdPetugasA1.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasA1, "Petugas Point A-1");
        }else if (A2.isSelected() == true && KdPetugasA2.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasA2, "Petugas Point A-2");
        }else if (B1.isSelected() == true && KdPetugasB1.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB1, "Petugas Point B-1");
        }else if (B2.isSelected() == true && KdPetugasB2.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB2, "Petugas Point B-2");
        }else if (B3.isSelected() == true && KdPetugasB3.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB3, "Petugas Point B-3");
        }else if (B4.isSelected() == true && KdPetugasB4.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB4, "Petugas Point B-4");
        }else if (B5.isSelected() == true && KdPetugasB5.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB5, "Petugas Point B-5");
        }else if (B6.isSelected() == true && KdPetugasB6.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB6, "Petugas Point B-6");
        }else if (B7.isSelected() == true && KdPetugasB7.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB7, "Petugas Point B-7");
        }else if (B8.isSelected() == true && KdPetugasB8.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB8, "Petugas Point B-8");
        }else if (B9.isSelected() == true && KdPetugasB9.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB9, "Petugas Point B-9");
        }else if (B10.isSelected() == true && KdPetugasB10.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB10, "Petugas Point B-10");
        }else if (B11.isSelected() == true && KdPetugasB11.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB11, "Petugas Point B-11");
        }else if (B12.isSelected() == true && KdPetugasB12.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasB12, "Petugas Point B-12");
        }else if (C1.isSelected() == true && KdPetugasC1.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasC1, "Petugas Point C-1");
        }else if (C2.isSelected() == true && KdPetugasC2.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasC2, "Petugas Point C-2");
        }else if (C3.isSelected() == true && KdPetugasC3.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasC3, "Petugas Point C-3");
        }else if (C4.isSelected() == true && KdPetugasC4.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasC4, "Petugas Point C-4");
        }else if (C5.isSelected() == true && KdPetugasC5.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasC5, "Petugas Point C-5");
        }else if (C6.isSelected() == true && KdPetugasC6.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasC6, "Petugas Point C-6");
        }else if (C7.isSelected() == true && KdPetugasC7.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasC7, "Petugas Point C-7");
        }else if (C8.isSelected() == true && KdPetugasC8.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasC8, "Petugas Point C-8");
        }else if (C9.isSelected() == true && KdPetugasC9.getText().trim().equals("")) {
            Valid.textKosong(KdPetugasC9, "Petugas Point C-9");
        }else if(A1.isSelected()==false && A2.isSelected()==false && B1.isSelected()==false && B2.isSelected()==false 
                && B3.isSelected()==false && B4.isSelected()==false && B5.isSelected()==false && B6.isSelected()==false 
                && B7.isSelected()==false && B8.isSelected()==false && B9.isSelected()==false && B10.isSelected()==false 
                && B11.isSelected()==false && B12.isSelected()==false && C1.isSelected() == false && C2.isSelected() == false 
                && C3.isSelected() == false && C4.isSelected() == false && C5.isSelected() == false && C6.isSelected() == false 
                && C7.isSelected() == false && C8.isSelected() == false && C9.isSelected() == false){
           JOptionPane.showMessageDialog(null,"Belum ada yang di centang");
        }else{
            if (Sequel.cariInteger("select count(discharge_planning_customrsms.no_rawat) from discharge_planning_customrsms where discharge_planning_customrsms.no_rawat=?", TNoRw.getText()) > 0) {
               update();
            }else{
               simpan();
            }
           
        }
          
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRM.getText().trim().equals("")){
            Valid.textKosong(TNoRw,"Nama Pasien");
        }else{
            if(Sequel.cariInteger("select count(discharge_planning_customrsms.no_rawat) from discharge_planning_customrsms where discharge_planning_customrsms.no_rawat=?", TNoRw.getText()) <= 0){
                JOptionPane.showMessageDialog(null,"Data Discharge Planning Masih Kosong");
            }else{
                perawatpj.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
                perawatpj.setLocationRelativeTo(internalFrame1);
                perawatpj.setNoRm2(TNoRw.getText());
                perawatpj.setVisible(true);
            }
                
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
    
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        perawatpj.dispose();
        dispose();
}//GEN-LAST:event_BtnKeluarActionPerformed

    private void BtnKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnKeluarKeyPressed
//        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
//            BtnKeluarActionPerformed(null);
//        }else{Valid.pindah(evt,BtnEdit,TCari);}
}//GEN-LAST:event_BtnKeluarKeyPressed

    private void BtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPrintActionPerformed
        if(Sequel.cariInteger("select count(discharge_planning_customrsms.no_rawat) from discharge_planning_customrsms where discharge_planning_customrsms.no_rawat=?", TNoRw.getText()) > 0){
            Map<String, Object> param = new HashMap<>();    
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            param.put("norawat",TNoRw.getText());
            try {
                ps=koneksi.prepareStatement("select pegawai.nama AS nama FROM perawatpj_discharge_planning_customrsms INNER JOIN pegawai on perawatpj_discharge_planning_customrsms.nip = pegawai.nik WHERE perawatpj_discharge_planning_customrsms.no_rawat=?");
                try {
                    ps.setString(1,TNoRw.getText());
                    rs=ps.executeQuery();
                    i=2;
                    while(rs.next()){
                        if(i==2){
                            param.put("nama_perawat",rs.getString("nama"));
                        }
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
            Valid.MyReport("rptDischargePlanning.jasper","report","::[ Checklist Discharge Planning ]::",param);
        }else{
            JOptionPane.showMessageDialog(null,"Data Discharge Planning Masih Kosong");
        }
        
}//GEN-LAST:event_BtnPrintActionPerformed

    private void BtnPrintKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPrintKeyPressed
       
}//GEN-LAST:event_BtnPrintKeyPressed

    private void TNoRwKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRwKeyPressed
       
    }//GEN-LAST:event_TNoRwKeyPressed

    private void BtnPetugasA1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasA1ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(0); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasA1ActionPerformed

    private void BtnPetugasA1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasA1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasA1KeyPressed

    private void TglA1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglA1KeyPressed
     
    }//GEN-LAST:event_TglA1KeyPressed

    private void BtnPetugasA2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasA2ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(1); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasA2ActionPerformed

    private void BtnPetugasA2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasA2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasA2KeyPressed

    private void TglA2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglA2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglA2KeyPressed

    private void A1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_A1ActionPerformed
        if(A1.isSelected()==true){
           BtnPetugasA1.setEnabled(true);
           TglA1.setEnabled(true);
        }else if(A1.isSelected()==false){
            BtnPetugasA1.setEnabled(false);
            TglA1.setEnabled(false);
        }
    }//GEN-LAST:event_A1ActionPerformed

    private void A2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_A2ActionPerformed
       if(A2.isSelected()==true){
           BtnPetugasA2.setEnabled(true);
           TglA2.setEnabled(true);
         
        }else if(A2.isSelected()==false){
            BtnPetugasA2.setEnabled(false);
            TglA2.setEnabled(false);
           
        }
    }//GEN-LAST:event_A2ActionPerformed

    private void BtnPetugasB1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB1ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(2); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB1ActionPerformed

    private void BtnPetugasB1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB1KeyPressed

    private void TglB1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB1KeyPressed

    private void B1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B1ActionPerformed
        if(B1.isSelected()==true){
           BtnPetugasB1.setEnabled(true);
           TglB1.setEnabled(true);
         
        }else if(B1.isSelected()==false){
            BtnPetugasB1.setEnabled(false);
            TglB1.setEnabled(false);
         
        }
    }//GEN-LAST:event_B1ActionPerformed

    private void BtnPetugasB2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB2ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(3); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB2ActionPerformed

    private void BtnPetugasB2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB2KeyPressed

    private void TglB2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB2KeyPressed

    private void B2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B2ActionPerformed
        if(B2.isSelected()==true){
           BtnPetugasB2.setEnabled(true);
           TglB2.setEnabled(true);
        }else if(B2.isSelected()==false){
            BtnPetugasB2.setEnabled(false);
            TglB2.setEnabled(false);
         
        }
    }//GEN-LAST:event_B2ActionPerformed

    private void BtnPetugasB3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB3ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(4); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB3ActionPerformed

    private void BtnPetugasB3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB3KeyPressed

    private void TglB3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB3KeyPressed

    private void B3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B3ActionPerformed
        if(B3.isSelected()==true){
           BtnPetugasB3.setEnabled(true);
           TglB3.setEnabled(true);
        }else if(B3.isSelected()==false){
            BtnPetugasB3.setEnabled(false);
            TglB3.setEnabled(false);
         
        }
    }//GEN-LAST:event_B3ActionPerformed

    private void BtnPetugasB4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB4ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(5); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB4ActionPerformed

    private void BtnPetugasB4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB4KeyPressed

    private void TglB4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB4KeyPressed

    private void B4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B4ActionPerformed
        if(B4.isSelected()==true){
           BtnPetugasB4.setEnabled(true);
           TglB4.setEnabled(true);
        }else if(B4.isSelected()==false){
            BtnPetugasB4.setEnabled(false);
            TglB4.setEnabled(false);
         
        }
    }//GEN-LAST:event_B4ActionPerformed

    private void BtnPetugasB5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB5ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(6); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB5ActionPerformed

    private void BtnPetugasB5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB5KeyPressed

    private void TglB5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB5KeyPressed

    private void B5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B5ActionPerformed
        if(B5.isSelected()==true){
           BtnPetugasB5.setEnabled(true);
           TglB5.setEnabled(true);
        }else if(B5.isSelected()==false){
            BtnPetugasB5.setEnabled(false);
            TglB5.setEnabled(false);
         
        }
    }//GEN-LAST:event_B5ActionPerformed

    private void BtnPetugasB6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB6ActionPerformed
          DlgCariPegawai pegawai = pegawaiList.get(7); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB6ActionPerformed

    private void BtnPetugasB6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB6KeyPressed

    private void TglB6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB6KeyPressed

    private void B6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B6ActionPerformed
       if(B6.isSelected()==true){
           BtnPetugasB6.setEnabled(true);
           TglB6.setEnabled(true);
        }else if(B6.isSelected()==false){
            BtnPetugasB6.setEnabled(false);
            TglB6.setEnabled(false);
         
        }
    }//GEN-LAST:event_B6ActionPerformed

    private void BtnPetugasB7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB7ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(8); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB7ActionPerformed

    private void BtnPetugasB7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB7KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB7KeyPressed

    private void TglB7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB7KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB7KeyPressed

    private void B7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B7ActionPerformed
        if(B7.isSelected()==true){
           BtnPetugasB7.setEnabled(true);
           TglB7.setEnabled(true);
        }else if(B7.isSelected()==false){
            BtnPetugasB7.setEnabled(false);
            TglB7.setEnabled(false);
         
        }
    }//GEN-LAST:event_B7ActionPerformed

    private void BtnPetugasB8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB8ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(9); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB8ActionPerformed

    private void BtnPetugasB8KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB8KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB8KeyPressed

    private void TglB8KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB8KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB8KeyPressed

    private void B8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B8ActionPerformed
       if(B8.isSelected()==true){
           BtnPetugasB8.setEnabled(true);
           TglB8.setEnabled(true);
        }else if(B8.isSelected()==false){
            BtnPetugasB8.setEnabled(false);
            TglB8.setEnabled(false);
         
        }
    }//GEN-LAST:event_B8ActionPerformed

    private void BtnPetugasB9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB9ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(10); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB9ActionPerformed

    private void BtnPetugasB9KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB9KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB9KeyPressed

    private void TglB9KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB9KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB9KeyPressed

    private void B9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B9ActionPerformed
       if(B9.isSelected()==true){
           BtnPetugasB9.setEnabled(true);
           TglB9.setEnabled(true);
        }else if(B9.isSelected()==false){
            BtnPetugasB9.setEnabled(false);
            TglB9.setEnabled(false);
         
        }
    }//GEN-LAST:event_B9ActionPerformed

    private void BtnPetugasB10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB10ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(11); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB10ActionPerformed

    private void BtnPetugasB10KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB10KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB10KeyPressed

    private void TglB10KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB10KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB10KeyPressed

    private void B10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B10ActionPerformed
       if(B10.isSelected()==true){
           BtnPetugasB10.setEnabled(true);
           TglB10.setEnabled(true);
        }else if(B10.isSelected()==false){
            BtnPetugasB10.setEnabled(false);
            TglB10.setEnabled(false);
         
        }
    }//GEN-LAST:event_B10ActionPerformed

    private void BtnPetugasB11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB11ActionPerformed
         DlgCariPegawai pegawai = pegawaiList.get(12); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB11ActionPerformed

    private void BtnPetugasB11KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB11KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB11KeyPressed

    private void TglB11KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB11KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB11KeyPressed

    private void B11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B11ActionPerformed
       if(B11.isSelected()==true){
           BtnPetugasB11.setEnabled(true);
           TglB11.setEnabled(true);
        }else if(B11.isSelected()==false){
            BtnPetugasB11.setEnabled(false);
            TglB11.setEnabled(false);
         
        }
    }//GEN-LAST:event_B11ActionPerformed

    private void BtnPetugasB12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasB12ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(13); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasB12ActionPerformed

    private void BtnPetugasB12KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasB12KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasB12KeyPressed

    private void TglB12KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglB12KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglB12KeyPressed

    private void B12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B12ActionPerformed
      if(B12.isSelected()==true){
           BtnPetugasB12.setEnabled(true);
           TglB12.setEnabled(true);
        }else if(B12.isSelected()==false){
            BtnPetugasB12.setEnabled(false);
            TglB12.setEnabled(false);
         
        }
    }//GEN-LAST:event_B12ActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        
    }//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        String pj = Sequel.cariIsi("select perawatpj_discharge_planning_customrsms.nip from perawatpj_discharge_planning_customrsms where perawatpj_discharge_planning_customrsms.no_rawat=?", TNoRw.getText());
//        System.out.println(pj);
        if(Sequel.cariInteger("select count(discharge_planning_customrsms.no_rawat) from discharge_planning_customrsms where discharge_planning_customrsms.no_rawat=?", TNoRw.getText()) <= 0){
            JOptionPane.showMessageDialog(null,"Data Discharge Planning Masih Kosong");
        }else if(akses.getkode().equals("Admin Utama")){
            i = JOptionPane.showConfirmDialog(rootPane,"Yakin data mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
            if (i == JOptionPane.YES_OPTION) {
               hapus();
            }
        }else if(Sequel.cariInteger("select count(perawatpj_discharge_planning_customrsms.no_rawat) from perawatpj_discharge_planning_customrsms where perawatpj_discharge_planning_customrsms.no_rawat=?", TNoRw.getText()) > 0){
            if(akses.getkode().equals(pj)){
                i = JOptionPane.showConfirmDialog(rootPane,"Yakin data mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
                if (i == JOptionPane.YES_OPTION) {
                   hapus();
                }
            }else{
                JOptionPane.showMessageDialog(null,"Hanya Bisa dihapus Oleh Perawat PJ");
            }
        }else{
            JOptionPane.showMessageDialog(null,"Hanya Bisa dihapus Oleh Administrator");
        }
    }//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnPetugasC1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasC1ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(14); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasC1ActionPerformed

    private void BtnPetugasC1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasC1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasC1KeyPressed

    private void TglC1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglC1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglC1KeyPressed

    private void C1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_C1ActionPerformed
        if (C1.isSelected() == true) {
            BtnPetugasC1.setEnabled(true);
            TglC1.setEnabled(true);
        } else if (C1.isSelected() == false) {
            BtnPetugasC1.setEnabled(false);
            TglC1.setEnabled(false);
        }
    }//GEN-LAST:event_C1ActionPerformed

    private void BtnPetugasC2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasC2ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(15); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasC2ActionPerformed

    private void BtnPetugasC2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasC2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasC2KeyPressed

    private void TglC2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglC2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglC2KeyPressed

    private void C2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_C2ActionPerformed
        if (C2.isSelected() == true) {
            BtnPetugasC2.setEnabled(true);
            TglC2.setEnabled(true);
        } else if (C2.isSelected() == false) {
            BtnPetugasC2.setEnabled(false);
            TglC2.setEnabled(false);
        }
    }//GEN-LAST:event_C2ActionPerformed

    private void BtnPetugasC3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasC3ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(16); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasC3ActionPerformed

    private void BtnPetugasC3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasC3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasC3KeyPressed

    private void TglC3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglC3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglC3KeyPressed

    private void C3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_C3ActionPerformed
       if (C3.isSelected() == true) {
            BtnPetugasC3.setEnabled(true);
            TglC3.setEnabled(true);
        } else if (C3.isSelected() == false) {
            BtnPetugasC3.setEnabled(false);
            TglC3.setEnabled(false);
        }
    }//GEN-LAST:event_C3ActionPerformed

    private void BtnPetugasC4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasC4ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(17); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasC4ActionPerformed

    private void BtnPetugasC4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasC4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasC4KeyPressed

    private void TglC4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglC4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglC4KeyPressed

    private void C4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_C4ActionPerformed
        if (C4.isSelected() == true) {
            BtnPetugasC4.setEnabled(true);
            TglC4.setEnabled(true);
        } else if (C4.isSelected() == false) {
            BtnPetugasC4.setEnabled(false);
            TglC4.setEnabled(false);
        }

    }//GEN-LAST:event_C4ActionPerformed

    private void BtnPetugasC5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasC5ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(18); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasC5ActionPerformed

    private void BtnPetugasC5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasC5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasC5KeyPressed

    private void TglC5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglC5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglC5KeyPressed

    private void C5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_C5ActionPerformed
        if (C5.isSelected() == true) {
            BtnPetugasC5.setEnabled(true);
            TglC5.setEnabled(true);
        } else if (C5.isSelected() == false) {
            BtnPetugasC5.setEnabled(false);
            TglC5.setEnabled(false);
        }
    }//GEN-LAST:event_C5ActionPerformed

    private void BtnPetugasC6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasC6ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(19); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasC6ActionPerformed

    private void BtnPetugasC6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasC6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasC6KeyPressed

    private void TglC6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglC6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglC6KeyPressed

    private void C6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_C6ActionPerformed
        if (C6.isSelected() == true) {
            BtnPetugasC6.setEnabled(true);
            TglC6.setEnabled(true);
        } else if (C6.isSelected() == false) {
            BtnPetugasC6.setEnabled(false);
            TglC6.setEnabled(false);
        }
    }//GEN-LAST:event_C6ActionPerformed

    private void BtnPetugasC7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasC7ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(20); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasC7ActionPerformed

    private void BtnPetugasC7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasC7KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasC7KeyPressed

    private void TglC7KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglC7KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglC7KeyPressed

    private void C7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_C7ActionPerformed
        if (C7.isSelected() == true) {
            BtnPetugasC7.setEnabled(true);
            TglC7.setEnabled(true);
        } else if (C7.isSelected() == false) {
            BtnPetugasC7.setEnabled(false);
            TglC7.setEnabled(false);
        }
    }//GEN-LAST:event_C7ActionPerformed

    private void BtnPetugasC8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasC8ActionPerformed
        DlgCariPegawai pegawai = pegawaiList.get(21); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasC8ActionPerformed

    private void BtnPetugasC8KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasC8KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasC8KeyPressed

    private void TglC8KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglC8KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglC8KeyPressed

    private void C8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_C8ActionPerformed
       if (C8.isSelected() == true) {
            BtnPetugasC8.setEnabled(true);
            TglC8.setEnabled(true);
        } else if (C8.isSelected() == false) {
            BtnPetugasC8.setEnabled(false);
            TglC8.setEnabled(false);
        }


    }//GEN-LAST:event_C8ActionPerformed

    private void BtnPetugasC9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasC9ActionPerformed
       DlgCariPegawai pegawai = pegawaiList.get(22); // Ambil instance pertama dari pegawaiList
        pegawai.setSize(internalFrame1.getWidth() - 20, internalFrame1.getHeight() - 20);
        pegawai.setLocationRelativeTo(internalFrame1);
        pegawai.setAlwaysOnTop(false);
        pegawai.setVisible(true);
    }//GEN-LAST:event_BtnPetugasC9ActionPerformed

    private void BtnPetugasC9KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasC9KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasC9KeyPressed

    private void TglC9KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TglC9KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglC9KeyPressed

    private void C9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_C9ActionPerformed
        if (C9.isSelected() == true) {
            BtnPetugasC9.setEnabled(true);
            TglC9.setEnabled(true);
        } else if (C9.isSelected() == false) {
            BtnPetugasC9.setEnabled(false);
            TglC9.setEnabled(false);
        }
    }//GEN-LAST:event_C9ActionPerformed

    private void TglC5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TglC5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TglC5ActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMDischargePlanningPKU dialog = new RMDischargePlanningPKU(new javax.swing.JFrame(), true);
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
    private javax.swing.JCheckBox A1;
    private javax.swing.JCheckBox A2;
    private javax.swing.JCheckBox B1;
    private javax.swing.JCheckBox B10;
    private javax.swing.JCheckBox B11;
    private javax.swing.JCheckBox B12;
    private javax.swing.JCheckBox B2;
    private javax.swing.JCheckBox B3;
    private javax.swing.JCheckBox B4;
    private javax.swing.JCheckBox B5;
    private javax.swing.JCheckBox B6;
    private javax.swing.JCheckBox B7;
    private javax.swing.JCheckBox B8;
    private javax.swing.JCheckBox B9;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPetugasA1;
    private widget.Button BtnPetugasA2;
    private widget.Button BtnPetugasB1;
    private widget.Button BtnPetugasB10;
    private widget.Button BtnPetugasB11;
    private widget.Button BtnPetugasB12;
    private widget.Button BtnPetugasB2;
    private widget.Button BtnPetugasB3;
    private widget.Button BtnPetugasB4;
    private widget.Button BtnPetugasB5;
    private widget.Button BtnPetugasB6;
    private widget.Button BtnPetugasB7;
    private widget.Button BtnPetugasB8;
    private widget.Button BtnPetugasB9;
    private widget.Button BtnPetugasC1;
    private widget.Button BtnPetugasC2;
    private widget.Button BtnPetugasC3;
    private widget.Button BtnPetugasC4;
    private widget.Button BtnPetugasC5;
    private widget.Button BtnPetugasC6;
    private widget.Button BtnPetugasC7;
    private widget.Button BtnPetugasC8;
    private widget.Button BtnPetugasC9;
    private widget.Button BtnPrint;
    private widget.Button BtnSimpan;
    private javax.swing.JCheckBox C1;
    private javax.swing.JCheckBox C2;
    private javax.swing.JCheckBox C3;
    private javax.swing.JCheckBox C4;
    private javax.swing.JCheckBox C5;
    private javax.swing.JCheckBox C6;
    private javax.swing.JCheckBox C7;
    private javax.swing.JCheckBox C8;
    private javax.swing.JCheckBox C9;
    private widget.PanelBiasa FormInput;
    private widget.TextBox Jk;
    private widget.TextBox KdPetugasA1;
    private widget.TextBox KdPetugasA2;
    private widget.TextBox KdPetugasB1;
    private widget.TextBox KdPetugasB10;
    private widget.TextBox KdPetugasB11;
    private widget.TextBox KdPetugasB12;
    private widget.TextBox KdPetugasB2;
    private widget.TextBox KdPetugasB3;
    private widget.TextBox KdPetugasB4;
    private widget.TextBox KdPetugasB5;
    private widget.TextBox KdPetugasB6;
    private widget.TextBox KdPetugasB7;
    private widget.TextBox KdPetugasB8;
    private widget.TextBox KdPetugasB9;
    private widget.TextBox KdPetugasC1;
    private widget.TextBox KdPetugasC2;
    private widget.TextBox KdPetugasC3;
    private widget.TextBox KdPetugasC4;
    private widget.TextBox KdPetugasC5;
    private widget.TextBox KdPetugasC6;
    private widget.TextBox KdPetugasC7;
    private widget.TextBox KdPetugasC8;
    private widget.TextBox KdPetugasC9;
    private widget.TextBox NmPetugasA1;
    private widget.TextBox NmPetugasA2;
    private widget.TextBox NmPetugasB1;
    private widget.TextBox NmPetugasB10;
    private widget.TextBox NmPetugasB11;
    private widget.TextBox NmPetugasB12;
    private widget.TextBox NmPetugasB2;
    private widget.TextBox NmPetugasB3;
    private widget.TextBox NmPetugasB4;
    private widget.TextBox NmPetugasB5;
    private widget.TextBox NmPetugasB6;
    private widget.TextBox NmPetugasB7;
    private widget.TextBox NmPetugasB8;
    private widget.TextBox NmPetugasB9;
    private widget.TextBox NmPetugasC1;
    private widget.TextBox NmPetugasC2;
    private widget.TextBox NmPetugasC3;
    private widget.TextBox NmPetugasC4;
    private widget.TextBox NmPetugasC5;
    private widget.TextBox NmPetugasC6;
    private widget.TextBox NmPetugasC7;
    private widget.TextBox NmPetugasC8;
    private widget.TextBox NmPetugasC9;
    private javax.swing.JPanel PanelInput;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private widget.Tanggal TglA1;
    private widget.Tanggal TglA2;
    private widget.Tanggal TglB1;
    private widget.Tanggal TglB10;
    private widget.Tanggal TglB11;
    private widget.Tanggal TglB12;
    private widget.Tanggal TglB2;
    private widget.Tanggal TglB3;
    private widget.Tanggal TglB4;
    private widget.Tanggal TglB5;
    private widget.Tanggal TglB6;
    private widget.Tanggal TglB7;
    private widget.Tanggal TglB8;
    private widget.Tanggal TglB9;
    private widget.Tanggal TglC1;
    private widget.Tanggal TglC2;
    private widget.Tanggal TglC3;
    private widget.Tanggal TglC4;
    private widget.Tanggal TglC5;
    private widget.Tanggal TglC6;
    private widget.Tanggal TglC7;
    private widget.Tanggal TglC8;
    private widget.Tanggal TglC9;
    private widget.TextBox TglLahir;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel10;
    private widget.Label jLabel11;
    private widget.Label jLabel53;
    private widget.Label jLabel56;
    private widget.Label jLabel58;
    private widget.Label jLabel59;
    private widget.Label jLabel60;
    private widget.Label jLabel61;
    private widget.Label jLabel62;
    private widget.Label jLabel63;
    private widget.Label jLabel64;
    private widget.Label jLabel65;
    private widget.Label jLabel66;
    private widget.Label jLabel67;
    private widget.Label jLabel68;
    private widget.Label jLabel69;
    private widget.Label jLabel70;
    private widget.Label jLabel71;
    private widget.Label jLabel72;
    private widget.Label jLabel73;
    private widget.Label jLabel74;
    private widget.Label jLabel75;
    private widget.Label jLabel76;
    private widget.Label jLabel77;
    private widget.Label jLabel78;
    private widget.Label jLabel79;
    private widget.Label jLabel8;
    private widget.Label jLabel80;
    private widget.Label jLabel81;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator14;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private widget.Label label13;
    private widget.Label label14;
    private widget.Label label15;
    private widget.Label label16;
    private widget.Label label17;
    private widget.Label label18;
    private widget.Label label19;
    private widget.Label label20;
    private widget.Label label21;
    private widget.Label label22;
    private widget.Label label23;
    private widget.Label label24;
    private widget.Label label25;
    private widget.Label label26;
    private widget.Label label27;
    private widget.Label label28;
    private widget.Label label29;
    private widget.Label label30;
    private widget.Label label31;
    private widget.Label label32;
    private widget.Label label33;
    private widget.Label label34;
    private widget.Label label35;
    private widget.Label label36;
    private widget.Label label37;
    private widget.Label label38;
    private widget.Label label39;
    private widget.Label label40;
    private widget.Label label41;
    private widget.Label label42;
    private widget.Label label43;
    private widget.Label label44;
    private widget.Label label45;
    private widget.Label label46;
    private widget.Label label47;
    private widget.Label label48;
    private widget.Label label49;
    private widget.Label label50;
    private widget.Label label51;
    private widget.Label label52;
    private widget.Label label53;
    private widget.Label label54;
    private widget.Label label55;
    private widget.Label label56;
    private widget.Label label57;
    private widget.Label label58;
    private widget.panelisi panelGlass8;
    private widget.ScrollPane scrollInput;
    // End of variables declaration//GEN-END:variables



    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien, if(pasien.jk='L','LAKI-LAKI','PEREMPUAN') as jk,pasien.tgl_lahir,reg_periksa.tgl_registrasi,reg_periksa.jam_reg, "+
                    "concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) asal,TIMESTAMPDIFF(YEAR, pasien.tgl_lahir, CURDATE()) as tahun,"+
                    "pasien.no_tlp,pasien.umur from reg_periksa inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis "+
                    "inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel "+
                    "inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec "+
                    "inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab "+
                    "where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    //DTPCari1.setDate(rs.getDate("tgl_registrasi"));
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
        isRawat(); 
    }
    
    public void cekIsi(){
        // Untuk kode A (a1 sampai a2)
        prosesSemuaPetugas("a", 1, 2);
        // Untuk kode B (b1 sampai b12)
        prosesSemuaPetugas("b", 1, 12);
        // Untuk kode C (c1 sampai c9)
        prosesSemuaPetugas("c", 1, 9);
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getperencanaan_pemulangan());
        BtnHapus.setEnabled(akses.getperencanaan_pemulangan());
        BtnEdit.setEnabled(akses.getperencanaan_pemulangan());
        
//        if(akses.getjml2()>=1){
//            KdPetugas.setEditable(false);
//            BtnDokter.setEnabled(false);
//            KdPetugas.setText(akses.getkode());
//            NmPetugas.setText(petugas.tampil3(KdPetugas.getText()));
//            if(NmPetugas.getText().equals("")){
//                KdPetugas.setText("");
//                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
//            }
//        }            
    }
    
    private void checkList(){
        if(A1.isSelected()==true){
           tgl_a1 =  Valid.SetTgl(TglA1.getSelectedItem()+"")+" "+TglA1.getSelectedItem().toString().substring(11,19);
           kode_pegawai_a1 = KdPetugasA1.getText();
        }else if(A1.isSelected()==false){
            kode_pegawai_a1 = null;
            tgl_a1 = "0001-01-01 00:00:00";
        }
        if(A2.isSelected()==true){
            tgl_a2 =  Valid.SetTgl(TglA2.getSelectedItem()+"")+" "+TglA2.getSelectedItem().toString().substring(11,19);
            kode_pegawai_a2 = KdPetugasA2.getText();
        }else if(A2.isSelected()==false){
            kode_pegawai_a2 = null;
            tgl_a2 = "0001-01-01 00:00:00";
        }
        if(B1.isSelected()==true){
            tgl_B1 =  Valid.SetTgl(TglB1.getSelectedItem()+"")+" "+TglB1.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B1 = KdPetugasB1.getText();
        }else if(B1.isSelected()==false){
            kode_pegawai_B1 = null;
            tgl_B1 = "0001-01-01 00:00:00";
        }
        if(B2.isSelected()==true){
            tgl_B2 =  Valid.SetTgl(TglB2.getSelectedItem()+"")+" "+TglB2.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B2 = KdPetugasB2.getText();
        }else if(B2.isSelected()==false){
            kode_pegawai_B2 = null;
            tgl_B2 = "0001-01-01 00:00:00";
        }
        if(B3.isSelected()==true){
            tgl_B3 =  Valid.SetTgl(TglB3.getSelectedItem()+"")+" "+TglB3.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B3 = KdPetugasB3.getText();
        }else if(B3.isSelected()==false){
            kode_pegawai_B3 = null;
            tgl_B3 = "0001-01-01 00:00:00";
        }
        if(B4.isSelected()==true){
            tgl_B4 =  Valid.SetTgl(TglB4.getSelectedItem()+"")+" "+TglB4.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B4 = KdPetugasB4.getText();
        }else if(B4.isSelected()==false){
            kode_pegawai_B4 = null;
            tgl_B4 = "0001-01-01 00:00:00";
        }
        if(B5.isSelected()==true){
            tgl_B5 =  Valid.SetTgl(TglB5.getSelectedItem()+"")+" "+TglB5.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B5 = KdPetugasB5.getText();
        }else if(B5.isSelected()==false){
            kode_pegawai_B5 = null;
            tgl_B5 = "0001-01-01 00:00:00";
        }
        if(B6.isSelected()==true){
            tgl_B6 =  Valid.SetTgl(TglB6.getSelectedItem()+"")+" "+TglB6.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B6 = KdPetugasB6.getText();
        }else if(B6.isSelected()==false){
            kode_pegawai_B6 = null;
            tgl_B6 = "0001-01-01 00:00:00";
        }
        if(B7.isSelected()==true){
            tgl_B7 =  Valid.SetTgl(TglB7.getSelectedItem()+"")+" "+TglB7.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B7 = KdPetugasB7.getText();
        }else if(B7.isSelected()==false){
            kode_pegawai_B7 = null;
            tgl_B7 = "0001-01-01 00:00:00";
        }
        if(B8.isSelected()==true){
            tgl_B8 =  Valid.SetTgl(TglB8.getSelectedItem()+"")+" "+TglB8.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B8 = KdPetugasB8.getText();
        }else if(B8.isSelected()==false){
            kode_pegawai_B8 = null;
            tgl_B8 = "0001-01-01 00:00:00";
        }
        if(B9.isSelected()==true){
            tgl_B9 =  Valid.SetTgl(TglB9.getSelectedItem()+"")+" "+TglB9.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B9 = KdPetugasB9.getText();
        }else if(B9.isSelected()==false){
            kode_pegawai_B9 = null;
            tgl_B9 = "0001-01-01 00:00:00";
        }
        if(B10.isSelected()==true){
            tgl_B10 =  Valid.SetTgl(TglB10.getSelectedItem()+"")+" "+TglB10.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B10 = KdPetugasB10.getText();
        }else if(B10.isSelected()==false){
            kode_pegawai_B10 = null;
            tgl_B10 = "0001-01-01 00:00:00";
        }
        if(B11.isSelected()==true){
            tgl_B11 =  Valid.SetTgl(TglB11.getSelectedItem()+"")+" "+TglB11.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B11 = KdPetugasB11.getText();
        }else if(B11.isSelected()==false){
            kode_pegawai_B11 = null;
            tgl_B11 = "0001-01-01 00:00:00";
        }
        if(B12.isSelected()==true){
            tgl_B12 =  Valid.SetTgl(TglB12.getSelectedItem()+"")+" "+TglB12.getSelectedItem().toString().substring(11,19);
            kode_pegawai_B12 = KdPetugasB12.getText();
        }else if(B12.isSelected()==false){
            kode_pegawai_B12 = null;
            tgl_B12 = "0001-01-01 00:00:00";
        }
        if(C1.isSelected() == true) {
            tgl_C1 = Valid.SetTgl(TglC1.getSelectedItem() + "") + " " + TglC1.getSelectedItem().toString().substring(11, 19);
            kode_pegawai_C1 = KdPetugasC1.getText();
        } else if(C1.isSelected() == false) {
            kode_pegawai_C1 = null;
            tgl_C1 = "0001-01-01 00:00:00";
        }

        if(C2.isSelected() == true) {
            tgl_C2 = Valid.SetTgl(TglC2.getSelectedItem() + "") + " " + TglC2.getSelectedItem().toString().substring(11, 19);
            kode_pegawai_C2 = KdPetugasC2.getText();
        } else if(C2.isSelected() == false) {
            kode_pegawai_C2 = null;
            tgl_C2 = "0001-01-01 00:00:00";
        }

        if(C3.isSelected() == true) {
            tgl_C3 = Valid.SetTgl(TglC3.getSelectedItem() + "") + " " + TglC3.getSelectedItem().toString().substring(11, 19);
            kode_pegawai_C3 = KdPetugasC3.getText();
        } else if(C3.isSelected() == false) {
            kode_pegawai_C3 = null;
            tgl_C3 = "0001-01-01 00:00:00";
        }

        if(C4.isSelected() == true) {
            tgl_C4 = Valid.SetTgl(TglC4.getSelectedItem() + "") + " " + TglC4.getSelectedItem().toString().substring(11, 19);
            kode_pegawai_C4 = KdPetugasC4.getText();
        } else if(C4.isSelected() == false) {
            kode_pegawai_C4 = null;
            tgl_C4 = "0001-01-01 00:00:00";
        }

        if(C5.isSelected() == true) {
            tgl_C5 = Valid.SetTgl(TglC5.getSelectedItem() + "") + " " + TglC5.getSelectedItem().toString().substring(11, 19);
            kode_pegawai_C5 = KdPetugasC5.getText();
        } else if(C5.isSelected() == false) {
            kode_pegawai_C5 = null;
            tgl_C5 = "0001-01-01 00:00:00";
        }

        if(C6.isSelected() == true) {
            tgl_C6 = Valid.SetTgl(TglC6.getSelectedItem() + "") + " " + TglC6.getSelectedItem().toString().substring(11, 19);
            kode_pegawai_C6 = KdPetugasC6.getText();
        } else if(C6.isSelected() == false) {
            kode_pegawai_C6 = null;
            tgl_C6 = "0001-01-01 00:00:00";
        }

        if(C7.isSelected() == true) {
            tgl_C7 = Valid.SetTgl(TglC7.getSelectedItem() + "") + " " + TglC7.getSelectedItem().toString().substring(11, 19);
            kode_pegawai_C7 = KdPetugasC7.getText();
        } else if(C7.isSelected() == false) {
            kode_pegawai_C7 = null;
            tgl_C7 = "0001-01-01 00:00:00";
        }

        if(C8.isSelected() == true) {
            tgl_C8 = Valid.SetTgl(TglC8.getSelectedItem() + "") + " " + TglC8.getSelectedItem().toString().substring(11, 19);
            kode_pegawai_C8 = KdPetugasC8.getText();
        } else if(C8.isSelected() == false) {
            kode_pegawai_C8 = null;
            tgl_C8 = "0001-01-01 00:00:00";
        }

        if(C9.isSelected() == true) {
            tgl_C9 = Valid.SetTgl(TglC9.getSelectedItem() + "") + " " + TglC9.getSelectedItem().toString().substring(11, 19);
            kode_pegawai_C9 = KdPetugasC9.getText();
        } else if(C9.isSelected() == false) {
            kode_pegawai_C9 = null;
            tgl_C9 = "0001-01-01 00:00:00";
        }

    }
   
    private void update(){
        checkList();
        if (Sequel.mengedittf(
            "discharge_planning_customrsms",
            "no_rawat=?",
            "tanggal_a1=?,nip_a1=?,tanggal_a2=?,nip_a2=?,tanggal_b1=?,nip_b1=?,tanggal_b2=?,nip_b2=?,tanggal_b3=?,nip_b3=?,tanggal_b4=?,nip_b4=?,tanggal_b5=?,nip_b5=?,tanggal_b6=?,nip_b6=?,tanggal_b7=?,nip_b7=?,tanggal_b8=?,nip_b8=?,tanggal_b9=?,nip_b9=?,tanggal_b10=?,nip_b10=?,tanggal_b11=?,nip_b11=?,tanggal_b12=?,nip_b12=?,tanggal_c1=?,nip_c1=?,tanggal_c2=?,nip_c2=?,tanggal_c3=?,nip_c3=?,tanggal_c4=?,nip_c4=?,tanggal_c5=?,nip_c5=?,tanggal_c6=?,nip_c6=?,tanggal_c7=?,nip_c7=?,tanggal_c8=?,nip_c8=?,tanggal_c9=?,nip_c9=?",
            47,
            new String[]{
                tgl_a1, kode_pegawai_a1,
                tgl_a2, kode_pegawai_a2,
                tgl_B1, kode_pegawai_B1,
                tgl_B2, kode_pegawai_B2,
                tgl_B3, kode_pegawai_B3,
                tgl_B4, kode_pegawai_B4,
                tgl_B5, kode_pegawai_B5,
                tgl_B6, kode_pegawai_B6,
                tgl_B7, kode_pegawai_B7,
                tgl_B8, kode_pegawai_B8,
                tgl_B9, kode_pegawai_B9,
                tgl_B10, kode_pegawai_B10,
                tgl_B11, kode_pegawai_B11,
                tgl_B12, kode_pegawai_B12,
                tgl_C1, kode_pegawai_C1,
                tgl_C2, kode_pegawai_C2,
                tgl_C3, kode_pegawai_C3,
                tgl_C4, kode_pegawai_C4,
                tgl_C5, kode_pegawai_C5,
                tgl_C6, kode_pegawai_C6,
                tgl_C7, kode_pegawai_C7,
                tgl_C8, kode_pegawai_C8,
                tgl_C9, kode_pegawai_C9,
                TNoRw.getText()
            }
        ) == true) {
            JOptionPane.showMessageDialog(null, "Proses update selesai...!!!!");
        }else{
            JOptionPane.showMessageDialog(null,"Proses update GAGAL...!!!!");
        }

    }
    
    private void simpan(){
        checkList();
        if(Sequel.menyimpantf(
                "discharge_planning_customrsms",
                "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?",
                "Discharge Planning",
                47,
            new String[]{
            TNoRw.getText(),
            tgl_a1,
            kode_pegawai_a1,
            tgl_a2,
            kode_pegawai_a2,
            tgl_B1,
            kode_pegawai_B1,
            tgl_B2,
            kode_pegawai_B3,
            tgl_B3,
            kode_pegawai_B3,
            tgl_B4,
            kode_pegawai_B4,
            tgl_B5,
            kode_pegawai_B5,
            tgl_B6,
            kode_pegawai_B6,
            tgl_B7,
            kode_pegawai_B7,
            tgl_B8,
            kode_pegawai_B8,
            tgl_B9,
            kode_pegawai_B9,
            tgl_B10,
            kode_pegawai_B10,
            tgl_B11,
            kode_pegawai_B11,
            tgl_B12,
            kode_pegawai_B12,
            tgl_C1,
            kode_pegawai_C1,
            tgl_C2,
            kode_pegawai_C2,
            tgl_C3,
            kode_pegawai_C3,
            tgl_C4,
            kode_pegawai_C4,
            tgl_C5, 
            kode_pegawai_C5,
            tgl_C6, 
            kode_pegawai_C6,
            tgl_C7, 
            kode_pegawai_C7,
            tgl_C8, 
            kode_pegawai_C8,
            tgl_C9, 
            kode_pegawai_C9
        })==true){
            JOptionPane.showMessageDialog(null,"Proses update selesai...!!!!");
        }else{
            JOptionPane.showMessageDialog(null,"Proses update GAGAL...!!!!");
        }
    }

    

    // Fungsi dinamis untuk memproses data berdasarkan kode
    private void prosesPetugas(String kode, widget.TextBox kdPetugas, widget.TextBox namaPetugas, JCheckBox checkBox, widget.Button button, JDateTimePicker dateChooser) {
        Sequel.cariIsi(
            "select discharge_planning_customrsms.nip_" + kode + " from discharge_planning_customrsms where discharge_planning_customrsms.no_rawat=?", 
            kdPetugas, 
            TNoRw.getText()
        );
        Sequel.cariIsi(
            "select pegawai.nama from pegawai where pegawai.nik=?", 
            namaPetugas, 
            kdPetugas.getText()
        );

        if (!kdPetugas.getText().trim().equals("")) {
            if (kdPetugas.getText().trim().equals(akses.getkode()) || akses.getkode().equals("Admin Utama")) {
                button.setEnabled(true);
                checkBox.setSelected(true);
                dateChooser.setEnabled(true);
                String tanggal = Sequel.cariIsi(
                    "select discharge_planning_customrsms.tanggal_" + kode + " from discharge_planning_customrsms where discharge_planning_customrsms.no_rawat=?", 
                    TNoRw.getText()
                );
                Valid.SetTgl2(dateChooser, tanggal);
            } else {
                button.setEnabled(false);
                checkBox.setSelected(true);
                checkBox.setEnabled(false);
                dateChooser.setEnabled(false);
                String tanggal = Sequel.cariIsi(
                    "select discharge_planning_customrsms.tanggal_" + kode + " from discharge_planning_customrsms where discharge_planning_customrsms.no_rawat=?", 
                    TNoRw.getText()
                );
                Valid.SetTgl2(dateChooser, tanggal);
            }
        } else {
            button.setEnabled(false);
            checkBox.setSelected(false);
            dateChooser.setEnabled(false);
        }
    }

    
    private void prosesSemuaPetugas(String prefix, int start, int end) {
        for (int i = start; i <= end; i++) {
            String kode = prefix.toLowerCase() + i; // kode seperti a1, a2, ..., c9
            prosesPetugas(
                kode.toUpperCase(),
                getKdPetugas(kode), // widget.TextBox KdPetugasA1, KdPetugasA2, dst.
                getNamaPetugas(kode), // widget.TextBox NmPetugasA1, NmPetugasA2, dst.
                getCheckBox(kode), // JCheckBox A1, A2, dst.
                getButton(kode), // JButton BtnPetugasA1, BtnPetugasA2, dst.
                getDateChooser(kode) // JDateChooser TglA1, TglA2, dst.
            );
        }
    }

    // Fungsi untuk mendapatkan referensi variabel berdasarkan kode
    private widget.TextBox getKdPetugas(String kode) {
        switch (kode) {
            case "a1": return KdPetugasA1;
            case "a2": return KdPetugasA2;
            
            case "b1": return KdPetugasB1;
            case "b2": return KdPetugasB2;
            case "b3": return KdPetugasB3;
            case "b4": return KdPetugasB4;
            case "b5": return KdPetugasB5;
            case "b6": return KdPetugasB6;
            case "b7": return KdPetugasB7;
            case "b8": return KdPetugasB8;
            case "b9": return KdPetugasB9;
            case "b10": return KdPetugasB10;
            case "b11": return KdPetugasB11;
            case "b12": return KdPetugasB12;
           
            case "c1": return KdPetugasC1;
            case "c2": return KdPetugasC2;
            case "c3": return KdPetugasC3;
            case "c4": return KdPetugasC4;
            case "c5": return KdPetugasC5;
            case "c6": return KdPetugasC6;
            case "c7": return KdPetugasC7;
            case "c8": return KdPetugasC8;
            case "c9": return KdPetugasC9;

            default: return null;
        }
    }

    private widget.TextBox getNamaPetugas(String kode) {
        switch (kode) {
            case "a1": return NmPetugasA1;
            case "a2": return NmPetugasA2;
            
            case "b1": return NmPetugasB1;
            case "b2": return NmPetugasB2;
            case "b3": return NmPetugasB3;
            case "b4": return NmPetugasB4;
            case "b5": return NmPetugasB5;
            case "b6": return NmPetugasB6;
            case "b7": return NmPetugasB7;
            case "b8": return NmPetugasB8;
            case "b9": return NmPetugasB9;
            case "b10": return NmPetugasB10;
            case "b11": return NmPetugasB11;
            case "b12": return NmPetugasB12;
           
            case "c1": return NmPetugasC1;
            case "c2": return NmPetugasC2;
            case "c3": return NmPetugasC3;
            case "c4": return NmPetugasC4;
            case "c5": return NmPetugasC5;
            case "c6": return NmPetugasC6;
            case "c7": return NmPetugasC7;
            case "c8": return NmPetugasC8;
            case "c9": return NmPetugasC9;
            default: return null;
        }
    }

    private JCheckBox getCheckBox(String kode) {
        switch (kode) {
            case "b1": return B1;
            case "b2": return B2;
            case "b3": return B3;
            case "b4": return B4;
            case "b5": return B5;
            case "b6": return B6;
            case "b7": return B7;
            case "b8": return B8;
            case "b9": return B9;
            case "b10": return B10;
            case "b11": return B11;
            case "b12": return B12;
            
            case "a1": return A1;
            case "a2": return A2;
            case "c1": return C1;
            case "c2": return C2;
            case "c3": return C3;
            case "c4": return C4;
            case "c5": return C5;
            case "c6": return C6;
            case "c7": return C7;
            case "c8": return C8;
            case "c9": return C9;

            default: return null;
        }
    }

    private widget.Button getButton(String kode) {
        switch (kode) {
            case "b1": return BtnPetugasB1;
            case "b2": return BtnPetugasB2;
            case "b3": return BtnPetugasB3;
            case "b4": return BtnPetugasB4;
            case "b5": return BtnPetugasB5;
            case "b6": return BtnPetugasB6;
            case "b7": return BtnPetugasB7;
            case "b8": return BtnPetugasB8;
            case "b9": return BtnPetugasB9;
            case "b10": return BtnPetugasB10;
            case "b11": return BtnPetugasB11;
            case "b12": return BtnPetugasB12;
            
            case "a1": return BtnPetugasA1;
            case "a2": return BtnPetugasA2;
            
            case "c1": return BtnPetugasC1;
            case "c2": return BtnPetugasC2;
            case "c3": return BtnPetugasC3;
            case "c4": return BtnPetugasC4;
            case "c5": return BtnPetugasC5;
            case "c6": return BtnPetugasC6;
            case "c7": return BtnPetugasC7;
            case "c8": return BtnPetugasC8;
            case "c9": return BtnPetugasC9;
            default: return null;
        }
    }

    private JDateTimePicker getDateChooser(String kode) {
        switch (kode) {
            case "b1": return TglB1;
            case "b2": return TglB2;
            case "b3": return TglB3;
            case "b4": return TglB4;
            case "b5": return TglB5;
            case "b6": return TglB6;
            case "b7": return TglB7;
            case "b8": return TglB8;
            case "b9": return TglB9;
            case "b10": return TglB10;
            case "b11": return TglB11;
            case "b12": return TglB12;
            
            case "a1": return TglA1;
            case "a2": return TglA2;
            
            case "c1": return TglC1;
            case "c2": return TglC2;
            case "c3": return TglC3;
            case "c4": return TglC4;
            case "c5": return TglC5;
            case "c6": return TglC6;
            case "c7": return TglC7;
            case "c8": return TglC8;
            case "c9": return TglC9;
            default: return null;
        }
    }
    
    
    private void hapus(){
        if(Sequel.queryu2tf("delete from discharge_planning_customrsms where no_rawat=?",1,new String[]{
            TNoRw.getText()
        })==true){
          Sequel.queryu("delete from perawatpj_discharge_planning_customrsms where no_rawat=?", TNoRw.getText());
          JOptionPane.showMessageDialog(null,"Berhasil menghapus..!!");
          perawatpj.dispose();
          dispose();
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }

}
