/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package rekammedis;

import fungsi.WarnaTable;
import fungsi.batasInput;
import fungsi.koneksiDB;
import fungsi.sekuel;
import fungsi.validasi;
import fungsi.akses;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.event.DocumentEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import kepegawaian.DlgCariDokter;
import kepegawaian.DlgCariPetugas;


/**
 *
 * @author perpustakaan
 */
public final class RMDataResumePasienRanapPerawatCustom extends javax.swing.JDialog {
    private final DefaultTableModel tabMode, tabMode2;
    private Connection koneksi=koneksiDB.condb();
    private sekuel Sequel=new sekuel();
    private validasi Valid=new validasi();
    private PreparedStatement ps,ps2;
    private ResultSet rs,rs2;
    private int i=0,pilihan=0,kuota=0,jmlparsial=0;   
    private DlgCariDokter dokter=new DlgCariDokter(null,false);
    private String kodekamar="",namakamar="",tglkeluar="",jamkeluar="",finger="",aktifjadwal="",resumbayi="";
    //Baru Custom
    private RMCariInstruksi cariinstruksi=new RMCariInstruksi(null,false);
    private RMCariInstruksi cariinstruksi2=new RMCariInstruksi(null,false);
    private RMCariPemeriksaan caripemeriksaan=new RMCariPemeriksaan(null,false);
    private RMCariPemeriksaan2 caripemeriksaanigd=new RMCariPemeriksaan2(null,false);
    private RMCariObatPulang2 cariobatpulang2=new RMCariObatPulang2(null,false);
    private RMCariBerkas cariberkas=new RMCariBerkas(null,false);
    private RMCariPlan cariplan=new RMCariPlan(null,false);
    //----
    private RMCariTindakan caritindakan=new RMCariTindakan(null,false);
    private RMCariJumlahObat cariobat=new RMCariJumlahObat(null,false);
    private RMCariObatPulang cariobatpulang=new RMCariObatPulang(null,false);
    
    //Baru Custom
    private RMInputDokterKontrol kontrol=new RMInputDokterKontrol(null,false);
    private DlgCariPetugas caripetugas=new DlgCariPetugas(null,false);

    private Date date = new Date();
    /** Creates new form DlgRujuk
     * @param parent
     * @param modal */
    public RMDataResumePasienRanapPerawatCustom(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        tabMode=new DefaultTableModel(null,new Object[]{
            "No.Rawat",
            "No.RM",
            "Nama Pasien",
            "Kode Dokter",
            "Dokter Penanggung Jawab",
            "NIP",
            "Perawat",
            "Kode Kamar",
            "Kamar/Ruang/Bangsal",
            "Tgl.Masuk",
            "Jam Masuk",
            "Tgl.Keluar",
            "Jam Keluar",
            "Diagnosa Awal",
            "Diagnosa Keluar",
            "Keadaan Pulang",
            "Tindakan Selama Perawatan",
            "Penyakit",
            "Diet",
            "Aktifitas",
            "Obat Pulang",
            "Berkas Pulang",
            "Keluarga",
            "Kode Bayar",
            "Cara Bayar",
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat.setModel(tabMode);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 25; i++) {
            TableColumn column = tbObat.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(75);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(70);
            }else if(i==8){
                column.setPreferredWidth(150);
            }else if(i==9){
                column.setPreferredWidth(65);
            }else if(i==10){
                column.setPreferredWidth(65);
            }else if(i==11){
                column.setPreferredWidth(65);
            }else if(i==12){
                column.setPreferredWidth(65);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setPreferredWidth(150);
            }else if(i==15){
                column.setPreferredWidth(200);
            }else if(i==16){
                column.setPreferredWidth(250);
            }else if(i==17){
                column.setPreferredWidth(250);
            }else if(i==18){
                column.setPreferredWidth(250);
            }else if(i==19){
                column.setPreferredWidth(250);
            }else if(i==20){
                column.setPreferredWidth(250);
            }else if(i==21){
                column.setPreferredWidth(250);
            }else if(i==22){
                column.setPreferredWidth(150);
            }else if(i==23){
                column.setPreferredWidth(75);
            }else if(i==24){
                column.setPreferredWidth(150);
            }
        }
        tbObat.setDefaultRenderer(Object.class, new WarnaTable());
        
        tabMode2=new DefaultTableModel(null,new Object[]{
            "No.Rawat",
            "No.RM",
            "Nama Pasien",
            "Kode Dokter",
            "Dokter Penanggung Jawab",
            "NIP",
            "Perawat",
            "Kode Kamar",
            "Kamar/Ruang/Bangsal",
            "Tgl.Masuk",
            "Jam Masuk",
            "Tgl.Keluar",
            "Jam Keluar",
            "Diagnosa Awal",
            "Diagnosa Keluar",
            "Keadaan Pulang",
            "Tindakan Selama Perawatan",
            "Penyakit",
            "Diet",
            "Aktifitas",
            "Obat Pulang",
            "Berkas Pulang",
            "Keluarga",
            "Kode Bayar",
            "Cara Bayar",
        }){
              @Override public boolean isCellEditable(int rowIndex, int colIndex){return false;}
        };
        tbObat2.setModel(tabMode2);

        //tbObat.setDefaultRenderer(Object.class, new WarnaTable(panelJudul.getBackground(),tbObat.getBackground()));
        tbObat2.setPreferredScrollableViewportSize(new Dimension(500,500));
        tbObat2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        for (i = 0; i < 25; i++) {
            TableColumn column = tbObat2.getColumnModel().getColumn(i);
            if(i==0){
                column.setPreferredWidth(105);
            }else if(i==1){
                column.setPreferredWidth(75);
            }else if(i==2){
                column.setPreferredWidth(150);
            }else if(i==3){
                column.setPreferredWidth(80);
            }else if(i==4){
                column.setPreferredWidth(150);
            }else if(i==5){
                column.setPreferredWidth(80);
            }else if(i==6){
                column.setPreferredWidth(150);
            }else if(i==7){
                column.setPreferredWidth(70);
            }else if(i==8){
                column.setPreferredWidth(150);
            }else if(i==9){
                column.setPreferredWidth(65);
            }else if(i==10){
                column.setPreferredWidth(65);
            }else if(i==11){
                column.setPreferredWidth(65);
            }else if(i==12){
                column.setPreferredWidth(65);
            }else if(i==13){
                column.setPreferredWidth(150);
            }else if(i==14){
                column.setPreferredWidth(150);
            }else if(i==15){
                column.setPreferredWidth(200);
            }else if(i==16){
                column.setPreferredWidth(250);
            }else if(i==17){
                column.setPreferredWidth(250);
            }else if(i==18){
                column.setPreferredWidth(250);
            }else if(i==19){
                column.setPreferredWidth(250);
            }else if(i==20){
                column.setPreferredWidth(250);
            }else if(i==21){
                column.setPreferredWidth(250);
            }else if(i==22){
                column.setPreferredWidth(150);
            }else if(i==23){
                column.setPreferredWidth(75);
            }else if(i==24){
                column.setPreferredWidth(150);
            }
        }
        tbObat2.setDefaultRenderer(Object.class, new WarnaTable());

        TNoRw.setDocument(new batasInput((byte)17).getKata(TNoRw));
        DiagnosaAwal.setDocument(new batasInput((int)70).getKata(DiagnosaAwal));
        DiagnosaKeluar.setDocument(new batasInput((int)70).getKata(DiagnosaKeluar));
       
        PemeriksaanFisik.setDocument(new batasInput((int)2000).getKata(PemeriksaanFisik));
    
        TindakanSelamaDiRS.setDocument(new batasInput((int)2000).getKata(TindakanSelamaDiRS));
        
       
        ObatPulang.setDocument(new batasInput((int)2000).getKata(ObatPulang));
        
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
                    KodeDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),0).toString());
                    NamaDokter.setText(dokter.getTable().getValueAt(dokter.getTable().getSelectedRow(),1).toString());
                    KodeDokter.requestFocus();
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
        
        caripetugas.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(caripetugas.getTable().getSelectedRow()!= -1){
                    KodePetugas.setText(caripetugas.getTable().getValueAt(caripetugas.getTable().getSelectedRow(),0).toString());
                    NamaPetugas.setText(caripetugas.getTable().getValueAt(caripetugas.getTable().getSelectedRow(),1).toString());
                    KodePetugas.requestFocus();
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
        
       
        caripemeriksaan.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(caripemeriksaan.getTable().getSelectedRow()!= -1){
                    PemeriksaanFisik.append(
                            "Objek :"+caripemeriksaan.getTable().getValueAt(caripemeriksaan.getTable().getSelectedRow(),2).toString()+", "+
                            "Suhu :"+caripemeriksaan.getTable().getValueAt(caripemeriksaan.getTable().getSelectedRow(),3).toString()+", "+
                            "Tensi :"+caripemeriksaan.getTable().getValueAt(caripemeriksaan.getTable().getSelectedRow(),4).toString()+", "+
                            "Nadi :"+caripemeriksaan.getTable().getValueAt(caripemeriksaan.getTable().getSelectedRow(),5).toString()+", "+
                            "RR :"+caripemeriksaan.getTable().getValueAt(caripemeriksaan.getTable().getSelectedRow(),6).toString()+", "+
                            "TB :"+caripemeriksaan.getTable().getValueAt(caripemeriksaan.getTable().getSelectedRow(),7).toString()+", "+
                            "BB :"+caripemeriksaan.getTable().getValueAt(caripemeriksaan.getTable().getSelectedRow(),8).toString()+", "+
                            "SPO :"+caripemeriksaan.getTable().getValueAt(caripemeriksaan.getTable().getSelectedRow(),9).toString()+", "+
                            "GCS :"+caripemeriksaan.getTable().getValueAt(caripemeriksaan.getTable().getSelectedRow(),10).toString()+", "+
                            "Kesadaran :"+caripemeriksaan.getTable().getValueAt(caripemeriksaan.getTable().getSelectedRow(),11).toString()+", ");
                    PemeriksaanFisik.requestFocus();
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
        
        caripemeriksaanigd.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(caripemeriksaanigd.getTable().getSelectedRow()!= -1){
                    PemeriksaanFisik.append(
                    "GCS :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),3).toString()+", "+
                    "Kesadaran :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),4).toString()+", "+
                    "TD :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),5).toString()+", "+
                    "Nadi :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),6).toString()+", "+
                    "RR :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),7).toString()+", "+
                    "Suhu :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),8).toString()+", "+
                    "SPO :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),9).toString()+", "+
                    "BB :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),10).toString()+", "+
                    "TB :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),11).toString()+", "+
                    "Kepala :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),12).toString()+", "+
                    "Mata :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),13).toString()+", "+
                    "Gigi & Mulut :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),14).toString()+", "+
                    "Leher :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),15).toString()+", "+
                    "Thoraks :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),16).toString()+", "+
                    "Abdomen :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),17).toString()+", "+
                    "Ekstremitas :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),18).toString()+", "+
                    "Genital & Anus :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),19).toString()+", "+
                    "Ket Fisik :"+caripemeriksaanigd.getTable().getValueAt(caripemeriksaanigd.getTable().getSelectedRow(),20).toString()+", ");
                    PemeriksaanFisik.requestFocus();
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
        
       
       
        
        caritindakan.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(caritindakan.getTable().getSelectedRow()!= -1){
                    TindakanSelamaDiRS.append(caritindakan.getTable().getValueAt(caritindakan.getTable().getSelectedRow(),2).toString()+", ");
                    TindakanSelamaDiRS.requestFocus();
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
        
//        cariobat.addWindowListener(new WindowListener() {
//            @Override
//            public void windowOpened(WindowEvent e) {}
//            @Override
//            public void windowClosing(WindowEvent e) {}
//            @Override
//            public void windowClosed(WindowEvent e) {
//                if(cariobat.getTable().getSelectedRow()!= -1){
//                    ObatSelamaDiRS.append(cariobat.getTable().getValueAt(cariobat.getTable().getSelectedRow(),2).toString()+", ");
//                    ObatSelamaDiRS.requestFocus();
//                }
//            }
//            @Override
//            public void windowIconified(WindowEvent e) {}
//            @Override
//            public void windowDeiconified(WindowEvent e) {}
//            @Override
//            public void windowActivated(WindowEvent e) {}
//            @Override
//            public void windowDeactivated(WindowEvent e) {}
//        });

       
        
        cariinstruksi2.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(cariinstruksi2.getTable().getSelectedRow()!= -1){
                    ObatPulang.append(cariinstruksi2.getTable().getValueAt(cariinstruksi2.getTable().getSelectedRow(),2).toString()+", ");
                    ObatPulang.requestFocus();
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

        cariobatpulang.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(cariobatpulang.getTable().getSelectedRow()!= -1){
                    ObatPulang.append(cariobatpulang.getTable().getValueAt(cariobatpulang.getTable().getSelectedRow(),2).toString()+"\n");
                    ObatPulang.requestFocus();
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
        
        cariobatpulang2.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(cariobatpulang2.getTable().getSelectedRow()!= -1){
                    ObatPulang.append(cariobatpulang2.getTable().getValueAt(cariobatpulang2.getTable().getSelectedRow(),5).toString()+", ");
                    ObatPulang.requestFocus();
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
        
        cariberkas.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(cariberkas.getTable().getSelectedRow()!= -1){
                    BerkasPulang.append(cariberkas.getTable().getValueAt(cariberkas.getTable().getSelectedRow(),0).toString()+", ");
                    BerkasPulang.requestFocus();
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
        
        
        cariplan.addWindowListener(new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {}
            @Override
            public void windowClosing(WindowEvent e) {}
            @Override
            public void windowClosed(WindowEvent e) {
                if(cariplan.getTable().getSelectedRow()!= -1){
                    ObatPulang.append(cariplan.getTable().getValueAt(cariplan.getTable().getSelectedRow(),2).toString()+", ");
                    ObatPulang.requestFocus();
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
        
        ChkInput.setSelected(false);
        isForm();
      
    }


    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        MnInputDokterKontrol = new javax.swing.JMenuItem();
        MnSuratKontrolResume = new javax.swing.JMenuItem();
        jPopupMenu2 = new javax.swing.JPopupMenu();
        MnInputDokterKontrol2 = new javax.swing.JMenuItem();
        MnSuratKontrolResume2 = new javax.swing.JMenuItem();
        jPopupMenu3 = new javax.swing.JPopupMenu();
        MnInputDokterKontrol1 = new javax.swing.JMenuItem();
        internalFrame1 = new widget.InternalFrame();
        TabRawat1 = new javax.swing.JTabbedPane();
        Scroll = new widget.ScrollPane();
        tbObat = new widget.Table();
        Scroll1 = new widget.ScrollPane();
        tbObat2 = new widget.Table();
        jPanel3 = new javax.swing.JPanel();
        panelGlass8 = new widget.panelisi();
        BtnSimpan = new widget.Button();
        BtnBatal = new widget.Button();
        BtnHapus = new widget.Button();
        BtnEdit = new widget.Button();
        jLabel7 = new widget.Label();
        LCount = new widget.Label();
        BtnKeluar = new widget.Button();
        panelGlass9 = new widget.panelisi();
        jLabel19 = new widget.Label();
        DTPCari1 = new widget.Tanggal();
        jLabel21 = new widget.Label();
        DTPCari2 = new widget.Tanggal();
        jLabel6 = new widget.Label();
        TCari = new widget.TextBox();
        BtnCari = new widget.Button();
        BtnAll = new widget.Button();
        PanelInput = new javax.swing.JPanel();
        ChkInput = new widget.CekBox();
        scrollInput = new widget.ScrollPane();
        FormInput = new widget.PanelBiasa();
        TNoRw = new widget.TextBox();
        TPasien = new widget.TextBox();
        TNoRM = new widget.TextBox();
        jLabel5 = new widget.Label();
        jLabel8 = new widget.Label();
        scrollPane3 = new widget.ScrollPane();
        PemeriksaanFisik = new widget.TextArea();
        label14 = new widget.Label();
        KodeDokter = new widget.TextBox();
        NamaDokter = new widget.TextBox();
        BtnDokter = new widget.Button();
        BtnDokter5 = new widget.Button();
        jLabel15 = new widget.Label();
        KdRuang = new widget.TextBox();
        jLabel16 = new widget.Label();
        Masuk = new widget.TextBox();
        Keluar = new widget.TextBox();
        jLabel18 = new widget.Label();
        JamMasuk = new widget.TextBox();
        jLabel20 = new widget.Label();
        JamKeluar = new widget.TextBox();
        jLabel22 = new widget.Label();
        KdPj = new widget.TextBox();
        label15 = new widget.Label();
        KodePetugas = new widget.TextBox();
        NamaPetugas = new widget.TextBox();
        jLabel23 = new widget.Label();
        DiagnosaKeluar = new widget.TextBox();
        jLabel24 = new widget.Label();
        DiagnosaAwal = new widget.TextBox();
        jLabel12 = new widget.Label();
        BtnDokter16 = new widget.Button();
        scrollPane7 = new widget.ScrollPane();
        TindakanSelamaDiRS = new widget.TextArea();
        CaraBayar = new widget.TextBox();
        NmRuang = new widget.TextBox();
        BtnDokter19 = new widget.Button();
        jLabel46 = new widget.Label();
        BtnDokter21 = new widget.Button();
        BtnDokter22 = new widget.Button();
        jLabel14 = new widget.Label();
        jLabel13 = new widget.Label();
        scrollPane8 = new widget.ScrollPane();
        Penyakit = new widget.TextArea();
        jLabel17 = new widget.Label();
        scrollPane9 = new widget.ScrollPane();
        Diet = new widget.TextArea();
        jLabel25 = new widget.Label();
        scrollPane10 = new widget.ScrollPane();
        Aktifitas = new widget.TextArea();
        jLabel26 = new widget.Label();
        scrollPane11 = new widget.ScrollPane();
        ObatPulang = new widget.TextArea();
        jLabel27 = new widget.Label();
        scrollPane12 = new widget.ScrollPane();
        BerkasPulang = new widget.TextArea();
        BtnDokter20 = new widget.Button();
        BtnPetugas = new widget.Button();
        jLabel28 = new widget.Label();
        Keluarga = new widget.TextBox();
        BtnaddKel = new widget.Button();
        BtnDokter23 = new widget.Button();

        jPopupMenu1.setName("jPopupMenu1"); // NOI18N
        jPopupMenu1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPopupMenu1MouseClicked(evt);
            }
        });

        MnInputDokterKontrol.setBackground(new java.awt.Color(255, 255, 254));
        MnInputDokterKontrol.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnInputDokterKontrol.setForeground(new java.awt.Color(50, 50, 50));
        MnInputDokterKontrol.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnInputDokterKontrol.setText("Input Dokter Kontrol");
        MnInputDokterKontrol.setName("MnInputDokterKontrol"); // NOI18N
        MnInputDokterKontrol.setPreferredSize(new java.awt.Dimension(220, 26));
        MnInputDokterKontrol.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnInputDokterKontrolActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnInputDokterKontrol);

        MnSuratKontrolResume.setBackground(new java.awt.Color(255, 255, 254));
        MnSuratKontrolResume.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnSuratKontrolResume.setForeground(new java.awt.Color(50, 50, 50));
        MnSuratKontrolResume.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/print.png"))); // NOI18N
        MnSuratKontrolResume.setText("Resume Keperawatan");
        MnSuratKontrolResume.setName("MnSuratKontrolResume"); // NOI18N
        MnSuratKontrolResume.setPreferredSize(new java.awt.Dimension(220, 26));
        MnSuratKontrolResume.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnSuratKontrolResumeActionPerformed(evt);
            }
        });
        jPopupMenu1.add(MnSuratKontrolResume);

        jPopupMenu2.setName("jPopupMenu2"); // NOI18N

        MnInputDokterKontrol2.setBackground(new java.awt.Color(255, 255, 254));
        MnInputDokterKontrol2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnInputDokterKontrol2.setForeground(new java.awt.Color(50, 50, 50));
        MnInputDokterKontrol2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnInputDokterKontrol2.setText("Input Dokter Kontrol");
        MnInputDokterKontrol2.setName("MnInputDokterKontrol2"); // NOI18N
        MnInputDokterKontrol2.setPreferredSize(new java.awt.Dimension(220, 26));
        MnInputDokterKontrol2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnInputDokterKontrol2ActionPerformed(evt);
            }
        });
        jPopupMenu2.add(MnInputDokterKontrol2);

        MnSuratKontrolResume2.setBackground(new java.awt.Color(255, 255, 254));
        MnSuratKontrolResume2.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnSuratKontrolResume2.setForeground(new java.awt.Color(50, 50, 50));
        MnSuratKontrolResume2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/print.png"))); // NOI18N
        MnSuratKontrolResume2.setText("Resume Keperawatan Bayi");
        MnSuratKontrolResume2.setName("MnSuratKontrolResume2"); // NOI18N
        MnSuratKontrolResume2.setPreferredSize(new java.awt.Dimension(220, 26));
        MnSuratKontrolResume2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnSuratKontrolResume2ActionPerformed(evt);
            }
        });
        jPopupMenu2.add(MnSuratKontrolResume2);

        jPopupMenu3.setName("jPopupMenu3"); // NOI18N
        jPopupMenu3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPopupMenu3MouseClicked(evt);
            }
        });

        MnInputDokterKontrol1.setBackground(new java.awt.Color(255, 255, 254));
        MnInputDokterKontrol1.setFont(new java.awt.Font("Tahoma", 0, 11)); // NOI18N
        MnInputDokterKontrol1.setForeground(new java.awt.Color(50, 50, 50));
        MnInputDokterKontrol1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/category.png"))); // NOI18N
        MnInputDokterKontrol1.setText("Input Dokter Kontrol");
        MnInputDokterKontrol1.setName("MnInputDokterKontrol1"); // NOI18N
        MnInputDokterKontrol1.setPreferredSize(new java.awt.Dimension(220, 26));
        MnInputDokterKontrol1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MnInputDokterKontrol1ActionPerformed(evt);
            }
        });
        jPopupMenu3.add(MnInputDokterKontrol1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        internalFrame1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(240, 245, 235)), "::[ Data Resume Keperawatan ]::", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 11), new java.awt.Color(50, 50, 50))); // NOI18N
        internalFrame1.setFont(new java.awt.Font("Tahoma", 2, 12)); // NOI18N
        internalFrame1.setName("internalFrame1"); // NOI18N
        internalFrame1.setLayout(new java.awt.BorderLayout(1, 1));

        TabRawat1.setBackground(new java.awt.Color(255, 255, 254));
        TabRawat1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(241, 246, 236)));
        TabRawat1.setForeground(new java.awt.Color(50, 50, 50));
        TabRawat1.setName("TabRawat1"); // NOI18N
        TabRawat1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TabRawat1MouseClicked(evt);
            }
        });

        Scroll.setComponentPopupMenu(jPopupMenu1);
        Scroll.setName("Scroll"); // NOI18N
        Scroll.setOpaque(true);
        Scroll.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat.setAutoCreateRowSorter(true);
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

        TabRawat1.addTab("Data Resume Pasien", Scroll);

        Scroll1.setComponentPopupMenu(jPopupMenu2);
        Scroll1.setName("Scroll1"); // NOI18N
        Scroll1.setOpaque(true);
        Scroll1.setPreferredSize(new java.awt.Dimension(452, 200));

        tbObat2.setAutoCreateRowSorter(true);
        tbObat2.setToolTipText("Silahkan klik untuk memilih data yang mau diedit ataupun dihapus");
        tbObat2.setComponentPopupMenu(jPopupMenu2);
        tbObat2.setName("tbObat2"); // NOI18N
        tbObat2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbObat2MouseClicked(evt);
            }
        });
        tbObat2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tbObat2KeyPressed(evt);
            }
        });
        Scroll1.setViewportView(tbObat2);

        TabRawat1.addTab("Data Resume Bayi (Rawat Gabung)", Scroll1);

        internalFrame1.add(TabRawat1, java.awt.BorderLayout.CENTER);

        jPanel3.setName("jPanel3"); // NOI18N
        jPanel3.setOpaque(false);
        jPanel3.setPreferredSize(new java.awt.Dimension(44, 100));
        jPanel3.setLayout(new java.awt.BorderLayout(1, 1));

        panelGlass8.setName("panelGlass8"); // NOI18N
        panelGlass8.setPreferredSize(new java.awt.Dimension(44, 44));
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

        BtnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/Cancel-2-16x16.png"))); // NOI18N
        BtnBatal.setMnemonic('B');
        BtnBatal.setText("Baru");
        BtnBatal.setToolTipText("Alt+B");
        BtnBatal.setName("BtnBatal"); // NOI18N
        BtnBatal.setPreferredSize(new java.awt.Dimension(100, 30));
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
        panelGlass8.add(BtnBatal);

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

        jLabel7.setText("Record :");
        jLabel7.setName("jLabel7"); // NOI18N
        jLabel7.setPreferredSize(new java.awt.Dimension(80, 23));
        panelGlass8.add(jLabel7);

        LCount.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        LCount.setText("0");
        LCount.setName("LCount"); // NOI18N
        LCount.setPreferredSize(new java.awt.Dimension(70, 23));
        panelGlass8.add(LCount);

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

        jPanel3.add(panelGlass8, java.awt.BorderLayout.CENTER);

        panelGlass9.setName("panelGlass9"); // NOI18N
        panelGlass9.setPreferredSize(new java.awt.Dimension(44, 44));
        panelGlass9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 5, 9));

        jLabel19.setText("Tgl.Rawat :");
        jLabel19.setName("jLabel19"); // NOI18N
        jLabel19.setPreferredSize(new java.awt.Dimension(67, 23));
        panelGlass9.add(jLabel19);

        DTPCari1.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari1.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "28-08-2024" }));
        DTPCari1.setDisplayFormat("dd-MM-yyyy");
        DTPCari1.setName("DTPCari1"); // NOI18N
        DTPCari1.setOpaque(false);
        DTPCari1.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari1);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("s.d.");
        jLabel21.setName("jLabel21"); // NOI18N
        jLabel21.setPreferredSize(new java.awt.Dimension(23, 23));
        panelGlass9.add(jLabel21);

        DTPCari2.setForeground(new java.awt.Color(50, 70, 50));
        DTPCari2.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "28-08-2024" }));
        DTPCari2.setDisplayFormat("dd-MM-yyyy");
        DTPCari2.setName("DTPCari2"); // NOI18N
        DTPCari2.setOpaque(false);
        DTPCari2.setPreferredSize(new java.awt.Dimension(95, 23));
        panelGlass9.add(DTPCari2);

        jLabel6.setText("Key Word :");
        jLabel6.setName("jLabel6"); // NOI18N
        jLabel6.setPreferredSize(new java.awt.Dimension(90, 23));
        panelGlass9.add(jLabel6);

        TCari.setName("TCari"); // NOI18N
        TCari.setPreferredSize(new java.awt.Dimension(310, 23));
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
        panelGlass9.add(BtnAll);

        jPanel3.add(panelGlass9, java.awt.BorderLayout.PAGE_START);

        internalFrame1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        PanelInput.setName("PanelInput"); // NOI18N
        PanelInput.setOpaque(false);
        PanelInput.setPreferredSize(new java.awt.Dimension(192, 448));
        PanelInput.setLayout(new java.awt.BorderLayout(1, 1));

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

        scrollInput.setName("scrollInput"); // NOI18N
        scrollInput.setPreferredSize(new java.awt.Dimension(102, 5574));

        FormInput.setBackground(new java.awt.Color(250, 255, 245));
        FormInput.setBorder(null);
        FormInput.setName("FormInput"); // NOI18N
        FormInput.setPreferredSize(new java.awt.Dimension(100, 1100));
        FormInput.setLayout(null);

        TNoRw.setEditable(false);
        TNoRw.setHighlighter(null);
        TNoRw.setName("TNoRw"); // NOI18N
        TNoRw.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRwKeyPressed(evt);
            }
        });
        FormInput.add(TNoRw);
        TNoRw.setBounds(104, 10, 141, 23);

        TPasien.setEditable(false);
        TPasien.setComponentPopupMenu(jPopupMenu3);
        TPasien.setHighlighter(null);
        TPasien.setName("TPasien"); // NOI18N
        TPasien.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TPasienKeyPressed(evt);
            }
        });
        FormInput.add(TPasien);
        TPasien.setBounds(361, 10, 424, 23);

        TNoRM.setEditable(false);
        TNoRM.setHighlighter(null);
        TNoRM.setName("TNoRM"); // NOI18N
        TNoRM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TNoRMKeyPressed(evt);
            }
        });
        FormInput.add(TNoRM);
        TNoRM.setBounds(247, 10, 112, 23);

        jLabel5.setText("No.Rawat :");
        jLabel5.setName("jLabel5"); // NOI18N
        FormInput.add(jLabel5);
        jLabel5.setBounds(0, 10, 100, 23);

        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel8.setText("Keadaan pasien saat pulang :");
        jLabel8.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel8.setName("jLabel8"); // NOI18N
        FormInput.add(jLabel8);
        jLabel8.setBounds(90, 210, 210, 20);

        scrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane3.setName("scrollPane3"); // NOI18N

        PemeriksaanFisik.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        PemeriksaanFisik.setColumns(20);
        PemeriksaanFisik.setRows(5);
        PemeriksaanFisik.setName("PemeriksaanFisik"); // NOI18N
        PemeriksaanFisik.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PemeriksaanFisikKeyPressed(evt);
            }
        });
        scrollPane3.setViewportView(PemeriksaanFisik);

        FormInput.add(scrollPane3);
        scrollPane3.setBounds(90, 230, 650, 120);

        label14.setText("Dokter P.J. :");
        label14.setName("label14"); // NOI18N
        label14.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label14);
        label14.setBounds(0, 40, 100, 23);

        KodeDokter.setEditable(false);
        KodeDokter.setName("KodeDokter"); // NOI18N
        KodeDokter.setPreferredSize(new java.awt.Dimension(80, 23));
        KodeDokter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KodeDokterKeyPressed(evt);
            }
        });
        FormInput.add(KodeDokter);
        KodeDokter.setBounds(104, 40, 100, 23);

        NamaDokter.setEditable(false);
        NamaDokter.setName("NamaDokter"); // NOI18N
        NamaDokter.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NamaDokter);
        NamaDokter.setBounds(206, 40, 200, 23);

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
        BtnDokter.setBounds(409, 40, 28, 23);

        BtnDokter5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter5.setMnemonic('2');
        BtnDokter5.setToolTipText("Alt+2");
        BtnDokter5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        BtnDokter5.setName("BtnDokter5"); // NOI18N
        BtnDokter5.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokter5ActionPerformed(evt);
            }
        });
        FormInput.add(BtnDokter5);
        BtnDokter5.setBounds(750, 260, 30, 40);

        jLabel15.setText("Bangsal/Kamar :");
        jLabel15.setName("jLabel15"); // NOI18N
        FormInput.add(jLabel15);
        jLabel15.setBounds(445, 40, 90, 23);

        KdRuang.setEditable(false);
        KdRuang.setHighlighter(null);
        KdRuang.setName("KdRuang"); // NOI18N
        FormInput.add(KdRuang);
        KdRuang.setBounds(539, 40, 75, 23);

        jLabel16.setText("Tanggal Masuk :");
        jLabel16.setName("jLabel16"); // NOI18N
        FormInput.add(jLabel16);
        jLabel16.setBounds(0, 100, 100, 23);

        Masuk.setEditable(false);
        Masuk.setHighlighter(null);
        Masuk.setName("Masuk"); // NOI18N
        FormInput.add(Masuk);
        Masuk.setBounds(104, 100, 80, 23);

        Keluar.setEditable(false);
        Keluar.setHighlighter(null);
        Keluar.setName("Keluar"); // NOI18N
        FormInput.add(Keluar);
        Keluar.setBounds(104, 130, 80, 23);

        jLabel18.setText("Jam Masuk :");
        jLabel18.setName("jLabel18"); // NOI18N
        FormInput.add(jLabel18);
        jLabel18.setBounds(185, 100, 70, 23);

        JamMasuk.setEditable(false);
        JamMasuk.setHighlighter(null);
        JamMasuk.setName("JamMasuk"); // NOI18N
        FormInput.add(JamMasuk);
        JamMasuk.setBounds(259, 100, 70, 23);

        jLabel20.setText("Jam Keluar :");
        jLabel20.setName("jLabel20"); // NOI18N
        FormInput.add(jLabel20);
        jLabel20.setBounds(185, 130, 70, 23);

        JamKeluar.setEditable(false);
        JamKeluar.setHighlighter(null);
        JamKeluar.setName("JamKeluar"); // NOI18N
        FormInput.add(JamKeluar);
        JamKeluar.setBounds(259, 130, 70, 23);

        jLabel22.setText("Cara Bayar :");
        jLabel22.setName("jLabel22"); // NOI18N
        FormInput.add(jLabel22);
        jLabel22.setBounds(445, 70, 90, 23);

        KdPj.setEditable(false);
        KdPj.setHighlighter(null);
        KdPj.setName("KdPj"); // NOI18N
        FormInput.add(KdPj);
        KdPj.setBounds(539, 70, 50, 23);

        label15.setText("Petugas :");
        label15.setName("label15"); // NOI18N
        label15.setPreferredSize(new java.awt.Dimension(70, 23));
        FormInput.add(label15);
        label15.setBounds(0, 70, 100, 23);

        KodePetugas.setEditable(false);
        KodePetugas.setName("KodePetugas"); // NOI18N
        KodePetugas.setPreferredSize(new java.awt.Dimension(80, 23));
        KodePetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                KodePetugasActionPerformed(evt);
            }
        });
        KodePetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KodePetugasKeyPressed(evt);
            }
        });
        FormInput.add(KodePetugas);
        KodePetugas.setBounds(104, 70, 100, 23);

        NamaPetugas.setEditable(false);
        NamaPetugas.setName("NamaPetugas"); // NOI18N
        NamaPetugas.setPreferredSize(new java.awt.Dimension(207, 23));
        FormInput.add(NamaPetugas);
        NamaPetugas.setBounds(206, 70, 200, 23);

        jLabel23.setText("Diagnosa Keluar : ");
        jLabel23.setName("jLabel23"); // NOI18N
        FormInput.add(jLabel23);
        jLabel23.setBounds(351, 130, 120, 23);

        DiagnosaKeluar.setHighlighter(null);
        DiagnosaKeluar.setName("DiagnosaKeluar"); // NOI18N
        DiagnosaKeluar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaKeluarKeyPressed(evt);
            }
        });
        FormInput.add(DiagnosaKeluar);
        DiagnosaKeluar.setBounds(475, 130, 310, 23);

        jLabel24.setText("Diagnosa Awal Masuk :");
        jLabel24.setName("jLabel24"); // NOI18N
        FormInput.add(jLabel24);
        jLabel24.setBounds(351, 100, 120, 23);

        DiagnosaAwal.setHighlighter(null);
        DiagnosaAwal.setName("DiagnosaAwal"); // NOI18N
        DiagnosaAwal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DiagnosaAwalKeyPressed(evt);
            }
        });
        FormInput.add(DiagnosaAwal);
        DiagnosaAwal.setBounds(475, 100, 310, 23);

        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel12.setText("Pendidikan kesehatan dan nasehat yang diberikan :");
        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel12.setName("jLabel12"); // NOI18N
        FormInput.add(jLabel12);
        jLabel12.setBounds(90, 470, 320, 20);

        BtnDokter16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter16.setMnemonic('2');
        BtnDokter16.setToolTipText("Alt+2");
        BtnDokter16.setName("BtnDokter16"); // NOI18N
        BtnDokter16.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokter16ActionPerformed(evt);
            }
        });
        FormInput.add(BtnDokter16);
        BtnDokter16.setBounds(750, 400, 28, 30);

        scrollPane7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane7.setName("scrollPane7"); // NOI18N

        TindakanSelamaDiRS.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        TindakanSelamaDiRS.setColumns(20);
        TindakanSelamaDiRS.setRows(5);
        TindakanSelamaDiRS.setName("TindakanSelamaDiRS"); // NOI18N
        TindakanSelamaDiRS.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TindakanSelamaDiRSKeyPressed(evt);
            }
        });
        scrollPane7.setViewportView(TindakanSelamaDiRS);

        FormInput.add(scrollPane7);
        scrollPane7.setBounds(90, 380, 650, 70);

        CaraBayar.setEditable(false);
        CaraBayar.setHighlighter(null);
        CaraBayar.setName("CaraBayar"); // NOI18N
        FormInput.add(CaraBayar);
        CaraBayar.setBounds(591, 70, 194, 23);

        NmRuang.setEditable(false);
        NmRuang.setHighlighter(null);
        NmRuang.setName("NmRuang"); // NOI18N
        FormInput.add(NmRuang);
        NmRuang.setBounds(616, 40, 169, 23);

        BtnDokter19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter19.setMnemonic('2');
        BtnDokter19.setText("Obat Pulang");
        BtnDokter19.setToolTipText("Alt+2");
        BtnDokter19.setName("BtnDokter19"); // NOI18N
        BtnDokter19.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter19.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokter19ActionPerformed(evt);
            }
        });
        FormInput.add(BtnDokter19);
        BtnDokter19.setBounds(220, 890, 110, 23);

        jLabel46.setText("Tanggal Keluar :");
        jLabel46.setName("jLabel46"); // NOI18N
        FormInput.add(jLabel46);
        jLabel46.setBounds(0, 130, 100, 23);

        BtnDokter21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter21.setMnemonic('2');
        BtnDokter21.setText("Riwayat S.B.A.R");
        BtnDokter21.setToolTipText("Alt+2");
        BtnDokter21.setName("BtnDokter21"); // NOI18N
        BtnDokter21.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter21.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokter21ActionPerformed(evt);
            }
        });
        FormInput.add(BtnDokter21);
        BtnDokter21.setBounds(610, 890, 130, 20);

        BtnDokter22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter22.setMnemonic('2');
        BtnDokter22.setText("Riwayat Instruksi");
        BtnDokter22.setToolTipText("Alt+2");
        BtnDokter22.setName("BtnDokter22"); // NOI18N
        BtnDokter22.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter22.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokter22ActionPerformed(evt);
            }
        });
        FormInput.add(BtnDokter22);
        BtnDokter22.setBounds(460, 890, 140, 20);

        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel14.setText("Tindakan/Operasi Selama Perawatan :");
        jLabel14.setName("jLabel14"); // NOI18N
        FormInput.add(jLabel14);
        jLabel14.setBounds(90, 360, 210, 23);

        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel13.setText("1. Berkaitan dengan penyakit :");
        jLabel13.setName("jLabel13"); // NOI18N
        FormInput.add(jLabel13);
        jLabel13.setBounds(90, 490, 210, 23);

        scrollPane8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane8.setName("scrollPane8"); // NOI18N

        Penyakit.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Penyakit.setColumns(20);
        Penyakit.setRows(5);
        Penyakit.setName("Penyakit"); // NOI18N
        Penyakit.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                PenyakitKeyPressed(evt);
            }
        });
        scrollPane8.setViewportView(Penyakit);

        FormInput.add(scrollPane8);
        scrollPane8.setBounds(90, 510, 650, 60);

        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel17.setText("2. Berkaitan dengan diet :");
        jLabel17.setName("jLabel17"); // NOI18N
        FormInput.add(jLabel17);
        jLabel17.setBounds(90, 580, 210, 20);

        scrollPane9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane9.setName("scrollPane9"); // NOI18N

        Diet.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Diet.setColumns(20);
        Diet.setRows(5);
        Diet.setName("Diet"); // NOI18N
        Diet.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                DietKeyPressed(evt);
            }
        });
        scrollPane9.setViewportView(Diet);

        FormInput.add(scrollPane9);
        scrollPane9.setBounds(90, 600, 650, 60);

        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel25.setText("3. Berkaitan dengan aktifitas :");
        jLabel25.setName("jLabel25"); // NOI18N
        FormInput.add(jLabel25);
        jLabel25.setBounds(90, 670, 210, 20);

        scrollPane10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane10.setName("scrollPane10"); // NOI18N

        Aktifitas.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Aktifitas.setColumns(20);
        Aktifitas.setRows(5);
        Aktifitas.setName("Aktifitas"); // NOI18N
        Aktifitas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                AktifitasKeyPressed(evt);
            }
        });
        scrollPane10.setViewportView(Aktifitas);

        FormInput.add(scrollPane10);
        scrollPane10.setBounds(90, 690, 650, 70);

        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel26.setText("4. Berkaitan dengan obat-obatan yang diteruskan di rumah ( Oral, Injeksi IM/SC) :");
        jLabel26.setName("jLabel26"); // NOI18N
        FormInput.add(jLabel26);
        jLabel26.setBounds(90, 770, 410, 20);

        scrollPane11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane11.setName("scrollPane11"); // NOI18N

        ObatPulang.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        ObatPulang.setColumns(20);
        ObatPulang.setRows(5);
        ObatPulang.setName("ObatPulang"); // NOI18N
        ObatPulang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ObatPulangKeyPressed(evt);
            }
        });
        scrollPane11.setViewportView(ObatPulang);

        FormInput.add(scrollPane11);
        scrollPane11.setBounds(90, 790, 650, 90);

        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel27.setText("Yang disertakan waktu pulang");
        jLabel27.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel27.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel27.setName("jLabel27"); // NOI18N
        FormInput.add(jLabel27);
        jLabel27.setBounds(90, 920, 190, 20);

        scrollPane12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        scrollPane12.setName("scrollPane12"); // NOI18N

        BerkasPulang.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        BerkasPulang.setColumns(20);
        BerkasPulang.setRows(5);
        BerkasPulang.setName("BerkasPulang"); // NOI18N
        BerkasPulang.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BerkasPulangKeyPressed(evt);
            }
        });
        scrollPane12.setViewportView(BerkasPulang);

        FormInput.add(scrollPane12);
        scrollPane12.setBounds(90, 950, 650, 80);

        BtnDokter20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter20.setMnemonic('2');
        BtnDokter20.setToolTipText("Alt+2");
        BtnDokter20.setName("BtnDokter20"); // NOI18N
        BtnDokter20.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter20.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokter20ActionPerformed(evt);
            }
        });
        FormInput.add(BtnDokter20);
        BtnDokter20.setBounds(750, 970, 30, 20);

        BtnPetugas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnPetugas.setMnemonic('2');
        BtnPetugas.setToolTipText("Alt+2");
        BtnPetugas.setName("BtnPetugas"); // NOI18N
        BtnPetugas.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnPetugas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPetugasActionPerformed(evt);
            }
        });
        BtnPetugas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnPetugasKeyPressed(evt);
            }
        });
        FormInput.add(BtnPetugas);
        BtnPetugas.setBounds(409, 70, 28, 23);

        jLabel28.setText("Keluarga  Pasien :");
        jLabel28.setName("jLabel28"); // NOI18N
        FormInput.add(jLabel28);
        jLabel28.setBounds(351, 160, 120, 20);

        Keluarga.setHighlighter(null);
        Keluarga.setName("Keluarga"); // NOI18N
        Keluarga.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                KeluargaKeyPressed(evt);
            }
        });
        FormInput.add(Keluarga);
        Keluarga.setBounds(475, 160, 310, 23);

        BtnaddKel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/add-file-16x16.png"))); // NOI18N
        BtnaddKel.setMnemonic('3');
        BtnaddKel.setToolTipText("Alt+3");
        BtnaddKel.setName("BtnaddKel"); // NOI18N
        BtnaddKel.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnaddKel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnaddKelActionPerformed(evt);
            }
        });
        BtnaddKel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                BtnaddKelKeyPressed(evt);
            }
        });
        FormInput.add(BtnaddKel);
        BtnaddKel.setBounds(790, 160, 28, 23);

        BtnDokter23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture/190.png"))); // NOI18N
        BtnDokter23.setMnemonic('2');
        BtnDokter23.setText("Riwayat Plan");
        BtnDokter23.setToolTipText("Alt+2");
        BtnDokter23.setName("BtnDokter23"); // NOI18N
        BtnDokter23.setPreferredSize(new java.awt.Dimension(28, 23));
        BtnDokter23.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDokter23ActionPerformed(evt);
            }
        });
        FormInput.add(BtnDokter23);
        BtnDokter23.setBounds(330, 890, 120, 23);

        scrollInput.setViewportView(FormInput);

        PanelInput.add(scrollInput, java.awt.BorderLayout.CENTER);

        internalFrame1.add(PanelInput, java.awt.BorderLayout.PAGE_START);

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

    private void TPasienKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TPasienKeyPressed
        Valid.pindah(evt,TCari,BtnSimpan);
}//GEN-LAST:event_TPasienKeyPressed

    private void BtnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSimpanActionPerformed
        if(TNoRw.getText().equals("")||TNoRM.getText().equals("")||TPasien.getText().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(KodeDokter.getText().equals("")||NamaDokter.getText().equals("")){
            Valid.textKosong(BtnDokter,"Dokter Penanggung Jawab");
        }else if(KodePetugas.getText().equals("")||NamaPetugas.getText().equals("")){
            Valid.textKosong(BtnDokter,"Petugas / Perawat");
        }else if(DiagnosaAwal.getText().equals("")){
            Valid.textKosong(BtnDokter,"Diagnosa Awal");
        }else if(DiagnosaKeluar.getText().equals("")){
            Valid.textKosong(BtnDokter,"Diagnosa Keluar");
        }else{
          if(Sequel.menyimpantf("resume_pasien_ranap_keperawat_customrsms","?,?,?,?,?,?,?,?,?,?,?,?,?","No.Rawat",13,new String[]{
                TNoRw.getText(),
                KodeDokter.getText(),
                KodePetugas.getText(),
                DiagnosaAwal.getText(),
                DiagnosaKeluar.getText(),
                Keluarga.getText(),
                PemeriksaanFisik.getText(),
                TindakanSelamaDiRS.getText(),
                Penyakit.getText(),
                Diet.getText(),
                Aktifitas.getText(),
                ObatPulang.getText(),
                BerkasPulang.getText()
            })==true){
                if(resumbayi.equals("yes")){
                    tampil2();
                    LCount.setText(""+tabMode2.getRowCount());
                }else{
                    tabMode.addRow(new String[]{
                        TNoRw.getText(),
                        TNoRM.getText(),
                        TPasien.getText(),
                        KodeDokter.getText(),
                        NamaDokter.getText(),
                        KodePetugas.getText(),
                        NamaPetugas.getText(),
                        KdRuang.getText(),
                        NmRuang.getText(),
                        Masuk.getText(),
                        JamMasuk.getText(),
                        Keluar.getText(),
                        JamKeluar.getText(),
                        DiagnosaAwal.getText(),
                        DiagnosaKeluar.getText(),
                        PemeriksaanFisik.getText(),
                        TindakanSelamaDiRS.getText(),
                        Penyakit.getText(),
                        Diet.getText(),
                        Aktifitas.getText(),
                        ObatPulang.getText(),
                        BerkasPulang.getText(),
                        Keluarga.getText(),
                        KdPj.getText(),
                        CaraBayar.getText()
                    });
                    LCount.setText(""+tabMode.getRowCount());
                }
                emptTeks();
               
            }
        }
}//GEN-LAST:event_BtnSimpanActionPerformed

    private void BtnSimpanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnSimpanKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnSimpanActionPerformed(null);
        }else{
            Valid.pindah(evt,ObatPulang,BtnBatal);
        }
}//GEN-LAST:event_BtnSimpanKeyPressed

    private void BtnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBatalActionPerformed
        emptTeks();
        ChkInput.setSelected(true);
        isForm(); 
}//GEN-LAST:event_BtnBatalActionPerformed

    private void BtnBatalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnBatalKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            emptTeks();
        }else{Valid.pindah(evt, BtnSimpan, BtnHapus);}
}//GEN-LAST:event_BtnBatalKeyPressed

    private void BtnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnHapusActionPerformed
        if(resumbayi.equals("yes")){
            if(tbObat2.getSelectedRow()>-1){
                if(akses.getkode().equals("Admin Utama")){
                     i = JOptionPane.showConfirmDialog(rootPane,"Yakin data mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
                            if (i == JOptionPane.YES_OPTION) {
                                hapusbayi();
                            }

                }else{
                    if(KodePetugas.getText().equals(tbObat2.getValueAt(tbObat2.getSelectedRow(),5).toString())){
                       i = JOptionPane.showConfirmDialog(rootPane,"Yakin data mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
                            if (i == JOptionPane.YES_OPTION) {
                                hapusbayi();
                            }
                    }else{
                        JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                    }
                }
            }else{
                JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
            }       
        }else{
            if(tbObat.getSelectedRow()>-1){
               if(akses.getkode().equals("Admin Utama")){
                    i = JOptionPane.showConfirmDialog(rootPane,"Yakin data mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
                           if (i == JOptionPane.YES_OPTION) {
                               hapus();
                           }

               }else{
                   if(KodePetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
                      i = JOptionPane.showConfirmDialog(rootPane,"Yakin data mau dihapus..??","Konfirmasi",JOptionPane.YES_NO_OPTION);
                           if (i == JOptionPane.YES_OPTION) {
                               hapus();
                           }
                   }else{
                       JOptionPane.showMessageDialog(null,"Hanya bisa dihapus oleh petugas yang bersangkutan..!!");
                   }
               }
           }else{
               JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
           }       
        }    
             
            
}//GEN-LAST:event_BtnHapusActionPerformed

    private void BtnHapusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnHapusKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnHapusActionPerformed(null);
        }else{
            Valid.pindah(evt, BtnBatal, BtnEdit);
        }
}//GEN-LAST:event_BtnHapusKeyPressed

    private void BtnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditActionPerformed
        if(TNoRw.getText().equals("")||TNoRM.getText().equals("")||TPasien.getText().equals("")){
            Valid.textKosong(TNoRw,"Pasien");
        }else if(KodeDokter.getText().equals("")||NamaDokter.getText().equals("")){
            Valid.textKosong(BtnDokter,"Dokter Penanggung Jawab");
        }else{
            if(resumbayi.equals("yes")){
                if(tbObat2.getSelectedRow()>-1){
                    gantibayi();
//                    if(akses.getkode().equals("Admin Utama")){
//                        gantibayi();
//                    }else{
//                        if(KodePetugas.getText().equals(tbObat2.getValueAt(tbObat2.getSelectedRow(),5).toString())){
//                            gantibayi();
//                        }else{
//                            JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
//                        }
//                    }
                }else{
                    JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
               
                }
            }else{
                if(tbObat.getSelectedRow()>-1){
                      ganti();
//                    if(akses.getkode().equals("Admin Utama")){
//                        ganti();
//                    }else{
//                        if(KodePetugas.getText().equals(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString())){
//                            ganti();
//                        }else{
//                            JOptionPane.showMessageDialog(null,"Hanya bisa diganti oleh petugas yang bersangkutan..!!");
//                        }
//                    }
                }else{
                    JOptionPane.showMessageDialog(rootPane,"Silahkan anda pilih data terlebih dahulu..!!");
               
                }
            }
        }
}//GEN-LAST:event_BtnEditActionPerformed

    private void BtnEditKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnEditKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnEditActionPerformed(null);
        }
}//GEN-LAST:event_BtnEditKeyPressed

    private void BtnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnKeluarActionPerformed
        dokter.dispose();
        cariobat.dispose();
        caripemeriksaan.dispose();
        caritindakan.dispose();
        cariobatpulang.dispose();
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
//        switch (TabRawat1.getSelectedIndex()) {
//            case 0:
//                tampil();
//                break;
//            case 1:
//                tampil2();
//                break;
//            default:
//                break;
//        }        

        if(resumbayi.equals("yes")){
          tampil2();  
        }else{
          tampil();
        }    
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
        switch (TabRawat1.getSelectedIndex()) {
            case 0:
                tampil();
                break;
            case 1:
                tampil2();
                break;
            default:
                break;
        }      
}//GEN-LAST:event_BtnAllActionPerformed

    private void BtnAllKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnAllKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            tampil();
            TCari.setText("");
        }else{
            Valid.pindah(evt, BtnCari, TPasien);
        }
}//GEN-LAST:event_BtnAllKeyPressed

    private void TNoRMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TNoRMKeyPressed
        // Valid.pindah(evt, TNm, BtnSimpan);
}//GEN-LAST:event_TNoRMKeyPressed

    private void tbObatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObatMouseClicked
        if(tabMode.getRowCount()!=0){
            try {
                getData();
            } catch (java.lang.NullPointerException e) {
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
                    ChkInput.setSelected(true);
                    isForm(); 
                    getData();
                } catch (java.lang.NullPointerException e) {
                }
            }
        }
}//GEN-LAST:event_tbObatKeyPressed

    private void KodeDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KodeDokterKeyPressed
       
    }//GEN-LAST:event_KodeDokterKeyPressed

    private void BtnDokterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokterActionPerformed
        dokter.emptTeks();
        dokter.isCek();
        dokter.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        dokter.setLocationRelativeTo(internalFrame1);
        dokter.setVisible(true);
    }//GEN-LAST:event_BtnDokterActionPerformed

    private void BtnDokterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnDokterKeyPressed
       
    }//GEN-LAST:event_BtnDokterKeyPressed

    private void PemeriksaanFisikKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PemeriksaanFisikKeyPressed
//        Valid.pindah2(evt,KeluhanUtama,JalannyaPenyakit);
    }//GEN-LAST:event_PemeriksaanFisikKeyPressed

    private void ChkInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChkInputActionPerformed
        isForm();
    }//GEN-LAST:event_ChkInputActionPerformed

    private void BtnDokter5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokter5ActionPerformed
        if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            caripemeriksaan.setNoRawat(TNoRw.getText());
            caripemeriksaan.tampil();
            caripemeriksaan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            caripemeriksaan.setLocationRelativeTo(internalFrame1);
            caripemeriksaan.setVisible(true);
        } 
    }//GEN-LAST:event_BtnDokter5ActionPerformed

    private void KodePetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KodePetugasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KodePetugasKeyPressed

    private void BtnDokter16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokter16ActionPerformed
        if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            caritindakan.setNoRawat(TNoRw.getText());
            caritindakan.tampil();
            caritindakan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            caritindakan.setLocationRelativeTo(internalFrame1);
            caritindakan.setVisible(true);
        }
    }//GEN-LAST:event_BtnDokter16ActionPerformed

    private void TindakanSelamaDiRSKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TindakanSelamaDiRSKeyPressed
        
    }//GEN-LAST:event_TindakanSelamaDiRSKeyPressed

    private void ObatPulangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ObatPulangKeyPressed
//        Valid.pindah2(evt,Kontrol,BtnSimpan);
    }//GEN-LAST:event_ObatPulangKeyPressed

    private void BtnDokter19ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokter19ActionPerformed
        if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            cariobatpulang.setNoRawat(TNoRw.getText());
            cariobatpulang.tampil();
            cariobatpulang.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            cariobatpulang.setLocationRelativeTo(internalFrame1);
            cariobatpulang.setVisible(true);
        }
    }//GEN-LAST:event_BtnDokter19ActionPerformed

    private void DiagnosaAwalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaAwalKeyPressed
        Valid.pindah(evt,TCari,DiagnosaKeluar);
    }//GEN-LAST:event_DiagnosaAwalKeyPressed

    private void DiagnosaKeluarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DiagnosaKeluarKeyPressed
      
    }//GEN-LAST:event_DiagnosaKeluarKeyPressed

    private void MnSuratKontrolResumeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnSuratKontrolResumeActionPerformed
       if(tbObat.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();    
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            param.put("logo2",Sequel.cariGambar("select setting.logo from setting")); 
            param.put("norawat",tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            param.put("finger","Ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),4).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),3).toString():finger)+"\n"+Valid.SetTgl3(Keluar.getText())); 
            param.put("fingerkel", "Ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            param.put("fingerpetugas","Ditandatangani secara elektronik oleh "+tbObat.getValueAt(tbObat.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat.getValueAt(tbObat.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(Keluar.getText())); 
            //Dokter Kontrol
            try {
                ps=koneksi.prepareStatement("select resume_pasien_ranap_kontrol_customrsms.no_urut,dokter.nm_dokter, poliklinik.nm_poli,resume_pasien_ranap_kontrol_customrsms.hari_kontrol," +
                                            "resume_pasien_ranap_kontrol_customrsms.tgl_kontrol,resume_pasien_ranap_kontrol_customrsms.jam_kontrol " +
                                            "from resume_pasien_ranap_kontrol_customrsms inner join dokter on resume_pasien_ranap_kontrol_customrsms.kd_dokter=dokter.kd_dokter inner join poliklinik on resume_pasien_ranap_kontrol_customrsms.kd_poli=poliklinik.kd_poli where resume_pasien_ranap_kontrol_customrsms.no_rawat=? order by resume_pasien_ranap_kontrol_customrsms.no_urut ASC");
                try {
                    ps.setString(1,tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    i=2;
                    while(rs.next()){
                       if(i==2){
                           param.put("nourut1",rs.getString("no_urut"));
                           param.put("dokterkontrol1",rs.getString("nm_dokter"));
                           param.put("polikontrol1",rs.getString("nm_poli"));
                           param.put("harikontrol1",rs.getString("hari_kontrol"));
                           param.put("tglkontrol1",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol1",rs.getString("jam_kontrol"));
                       }
                       if(i==3){
                           param.put("nourut2",rs.getString("no_urut"));
                           param.put("dokterkontrol2",rs.getString("nm_dokter"));
                           param.put("polikontrol2",rs.getString("nm_poli"));
                           param.put("harikontrol2",rs.getString("hari_kontrol"));
                           param.put("tglkontrol2",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol2",rs.getString("jam_kontrol"));
                       }
                       if(i==4){
                           param.put("nourut3",rs.getString("no_urut"));
                           param.put("dokterkontrol3",rs.getString("nm_dokter"));
                           param.put("polikontrol3",rs.getString("nm_poli"));
                           param.put("harikontrol3",rs.getString("hari_kontrol"));
                           param.put("tglkontrol3",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol3",rs.getString("jam_kontrol"));
                       }
                       if(i==5){
                           param.put("nourut4",rs.getString("no_urut"));
                           param.put("dokterkontrol4",rs.getString("nm_dokter"));
                           param.put("polikontrol4",rs.getString("nm_poli"));
                           param.put("harikontrol4",rs.getString("hari_kontrol"));
                           param.put("tglkontrol4",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol4",rs.getString("jam_kontrol"));
                       }
                       if(i==6){
                           param.put("nourut5",rs.getString("no_urut"));
                           param.put("dokterkontrol5",rs.getString("nm_dokter"));
                           param.put("polikontrol5",rs.getString("nm_poli"));
                           param.put("harikontrol5",rs.getString("hari_kontrol"));
                           param.put("tglkontrol5",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol5",rs.getString("jam_kontrol"));
                       }
                       if(i==7){
                           param.put("nourut6",rs.getString("no_urut"));
                           param.put("dokterkontrol6",rs.getString("nm_dokter"));
                           param.put("polikontrol6",rs.getString("nm_poli"));
                           param.put("harikontrol6",rs.getString("hari_kontrol"));
                           param.put("tglkontrol6",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol6",rs.getString("jam_kontrol"));
                       }
                       i++;
                    }
                } catch (Exception e) {
                    System.out.println("Notif kontrol 1 : "+e);
                } finally{
                    if(rs!=null){
                        rs.close();
                    }
                    if(ps!=null){
                        ps.close();
                    }
                }
            } catch (Exception e) {
                System.out.println("Notif kontrol 2 : "+e);
            }
            param.put("ruang",KdRuang.getText()+" "+NmRuang.getText());
            param.put("tanggalkeluar",Valid.SetTgl3(Keluar.getText()));
            Valid.MyReport("rptLaporanResumeRanapKeperawatan.jasper","report","::[ Resume Keperawatan dan Rencana Pasien Pulang ]::",param);
        }
    }//GEN-LAST:event_MnSuratKontrolResumeActionPerformed

    private void MnInputDokterKontrolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnInputDokterKontrolActionPerformed
        if(TNoRw.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu pasien...!!!");
            TCari.requestFocus();
        }else{
            kontrol.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            kontrol.setLocationRelativeTo(internalFrame1);
            kontrol.isCek();
            kontrol.setNoRm(TNoRw.getText(),TNoRM.getText(),TPasien.getText());
            kontrol.tampil();
            kontrol.setVisible(true);
        }
    }//GEN-LAST:event_MnInputDokterKontrolActionPerformed

    private void TabRawat1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TabRawat1MouseClicked
       switch (TabRawat1.getSelectedIndex()) {
            case 0:
                tampil();
                break;
            case 1:
                tampil2();
                break;
            default:
                break;
        }      
    }//GEN-LAST:event_TabRawat1MouseClicked

    private void tbObat2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbObat2MouseClicked
       if(tabMode2.getRowCount()!=0){
            try {
                getDataBayi();
            } catch (java.lang.NullPointerException e) {
            }
        }
    }//GEN-LAST:event_tbObat2MouseClicked

    private void tbObat2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbObat2KeyPressed
//        if(tabMode2.getRowCount()!=0){
//            if((evt.getKeyCode()==KeyEvent.VK_ENTER)||(evt.getKeyCode()==KeyEvent.VK_UP)||(evt.getKeyCode()==KeyEvent.VK_DOWN)){
//                try {
//                    getDataBayi();
//                } catch (java.lang.NullPointerException e) {
//                }
//            }else if(evt.getKeyCode()==KeyEvent.VK_SPACE){
//                try {
//                    ChkInput.setSelected(true);
//                    isForm(); 
//                    getDataBayi();
//                } catch (java.lang.NullPointerException e) {
//                }
//            }
//        }
    }//GEN-LAST:event_tbObat2KeyPressed

    private void jPopupMenu1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPopupMenu1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jPopupMenu1MouseClicked

    private void BtnDokter21ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokter21ActionPerformed
        if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            cariobatpulang2.setNoRawat(TNoRw.getText());
            cariobatpulang2.tampil();
            cariobatpulang2.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            cariobatpulang2.setLocationRelativeTo(internalFrame1);
            cariobatpulang2.setVisible(true);
        }
    }//GEN-LAST:event_BtnDokter21ActionPerformed

    private void BtnDokter22ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokter22ActionPerformed
       if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            cariinstruksi2.setNoRawat(TNoRw.getText());
            cariinstruksi2.tampil();
            cariinstruksi2.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            cariinstruksi2.setLocationRelativeTo(internalFrame1);
            cariinstruksi2.setVisible(true);
        }
    }//GEN-LAST:event_BtnDokter22ActionPerformed

    private void PenyakitKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_PenyakitKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_PenyakitKeyPressed

    private void DietKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_DietKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_DietKeyPressed

    private void AktifitasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_AktifitasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_AktifitasKeyPressed

    private void BerkasPulangKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BerkasPulangKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BerkasPulangKeyPressed

    private void BtnDokter20ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokter20ActionPerformed
            cariberkas.setNoRawat(TNoRw.getText());
            cariberkas.tampil();
            cariberkas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            cariberkas.setLocationRelativeTo(internalFrame1);
            cariberkas.setVisible(true);
    }//GEN-LAST:event_BtnDokter20ActionPerformed

    private void BtnPetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPetugasActionPerformed
        i=1;
        caripetugas.isCek();
        caripetugas.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
        caripetugas.setLocationRelativeTo(internalFrame1);
        caripetugas.setAlwaysOnTop(false);
        caripetugas.setVisible(true);
    }//GEN-LAST:event_BtnPetugasActionPerformed

    private void BtnPetugasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnPetugasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnPetugasKeyPressed

    private void KodePetugasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KodePetugasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_KodePetugasActionPerformed

    private void KeluargaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_KeluargaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_KeluargaKeyPressed

    private void MnInputDokterKontrol2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnInputDokterKontrol2ActionPerformed
        if(TNoRw.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu pasien...!!!");
            TCari.requestFocus();
        }else{
            kontrol.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            kontrol.setLocationRelativeTo(internalFrame1);
            kontrol.isCek();
            kontrol.setNoRm(TNoRw.getText(),TNoRM.getText(),TPasien.getText());
            kontrol.tampil();
            kontrol.setVisible(true);
        }
    }//GEN-LAST:event_MnInputDokterKontrol2ActionPerformed

    private void MnSuratKontrolResume2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnSuratKontrolResume2ActionPerformed
       if(tbObat2.getSelectedRow()>-1){
            Map<String, Object> param = new HashMap<>();    
            param.put("namars",akses.getnamars());
            param.put("alamatrs",akses.getalamatrs());
            param.put("kotars",akses.getkabupatenrs());
            param.put("propinsirs",akses.getpropinsirs());
            param.put("kontakrs",akses.getkontakrs());
            param.put("emailrs",akses.getemailrs());   
            param.put("logo",Sequel.cariGambar("select setting.logo from setting"));
            param.put("logo2",Sequel.cariGambar("select setting.logo from setting")); 
            param.put("norawat",tbObat2.getValueAt(tbObat2.getSelectedRow(),0).toString());
            finger=Sequel.cariIsi("select sha1(sidikjari.sidikjari) from sidikjari inner join pegawai on pegawai.id=sidikjari.id where pegawai.nik=?",tbObat2.getValueAt(tbObat2.getSelectedRow(),3).toString());
            param.put("finger","Ditandatangani secara elektronik oleh "+tbObat2.getValueAt(tbObat2.getSelectedRow(),4).toString()+"\nID "+(finger.equals("")?tbObat2.getValueAt(tbObat2.getSelectedRow(),3).toString():finger)+"\n"+Valid.SetTgl3(Keluar.getText())); 
            param.put("fingerkel", "Ditandatangani secara elektronik oleh "+tbObat2.getValueAt(tbObat2.getSelectedRow(),22).toString());
            param.put("fingerpetugas","Ditandatangani secara elektronik oleh "+tbObat2.getValueAt(tbObat2.getSelectedRow(),6).toString()+"\nID "+(finger.equals("")?tbObat2.getValueAt(tbObat2.getSelectedRow(),5).toString():finger)+"\n"+Valid.SetTgl3(Keluar.getText())); 

            //Dokter Kontrol
            try {
                ps=koneksi.prepareStatement("select resume_pasien_ranap_kontrol_customrsms.no_urut,dokter.nm_dokter, poliklinik.nm_poli,resume_pasien_ranap_kontrol_customrsms.hari_kontrol," +
                                            "resume_pasien_ranap_kontrol_customrsms.tgl_kontrol,resume_pasien_ranap_kontrol_customrsms.jam_kontrol " +
                                            "from resume_pasien_ranap_kontrol_customrsms inner join dokter on resume_pasien_ranap_kontrol_customrsms.kd_dokter=dokter.kd_dokter inner join poliklinik on resume_pasien_ranap_kontrol_customrsms.kd_poli=poliklinik.kd_poli where resume_pasien_ranap_kontrol_customrsms.no_rawat=? order by resume_pasien_ranap_kontrol_customrsms.no_urut ASC");
                try {
                    ps.setString(1,tbObat2.getValueAt(tbObat2.getSelectedRow(),0).toString());
                    rs=ps.executeQuery();
                    i=2;
                    while(rs.next()){
                       if(i==2){
                           param.put("nourut1",rs.getString("no_urut"));
                           param.put("dokterkontrol1",rs.getString("nm_dokter"));
                           param.put("polikontrol1",rs.getString("nm_poli"));
                           param.put("harikontrol1",rs.getString("hari_kontrol"));
                           param.put("tglkontrol1",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol1",rs.getString("jam_kontrol"));
                       }
                       if(i==3){
                           param.put("nourut2",rs.getString("no_urut"));
                           param.put("dokterkontrol2",rs.getString("nm_dokter"));
                           param.put("polikontrol2",rs.getString("nm_poli"));
                           param.put("harikontrol2",rs.getString("hari_kontrol"));
                           param.put("tglkontrol2",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol2",rs.getString("jam_kontrol"));
                       }
                       if(i==4){
                           param.put("nourut3",rs.getString("no_urut"));
                           param.put("dokterkontrol3",rs.getString("nm_dokter"));
                           param.put("polikontrol3",rs.getString("nm_poli"));
                           param.put("harikontrol3",rs.getString("hari_kontrol"));
                           param.put("tglkontrol3",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol3",rs.getString("jam_kontrol"));
                       }
                       if(i==5){
                           param.put("nourut4",rs.getString("no_urut"));
                           param.put("dokterkontrol4",rs.getString("nm_dokter"));
                           param.put("polikontrol4",rs.getString("nm_poli"));
                           param.put("harikontrol4",rs.getString("hari_kontrol"));
                           param.put("tglkontrol4",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol4",rs.getString("jam_kontrol"));
                       }
                       if(i==6){
                           param.put("nourut5",rs.getString("no_urut"));
                           param.put("dokterkontrol5",rs.getString("nm_dokter"));
                           param.put("polikontrol5",rs.getString("nm_poli"));
                           param.put("harikontrol5",rs.getString("hari_kontrol"));
                           param.put("tglkontrol5",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol5",rs.getString("jam_kontrol"));
                       }
                       if(i==7){
                           param.put("nourut6",rs.getString("no_urut"));
                           param.put("dokterkontrol6",rs.getString("nm_dokter"));
                           param.put("polikontrol6",rs.getString("nm_poli"));
                           param.put("harikontrol6",rs.getString("hari_kontrol"));
                           param.put("tglkontrol6",Valid.SetTgl3(rs.getString("tgl_kontrol")));
                           param.put("jamkontrol6",rs.getString("jam_kontrol"));
                       }
                       i++;
                    }
                } catch (Exception e) {
                    System.out.println("Notif kontrol 1 : "+e);
                } finally{
                    if(rs!=null){
                        rs.close();
                    }
                    if(ps!=null){
                        ps.close();
                    }
                }
            } catch (Exception e) {
                System.out.println("Notif kontrol 2 : "+e);
            }
            param.put("ruang",KdRuang.getText()+" "+NmRuang.getText());
            param.put("tanggalkeluar",Valid.SetTgl3(Keluar.getText()));
            Valid.MyReport("rptLaporanResumeRanapKeperawatan.jasper","report","::[ Resume Keperawatan dan Rencana Pasien Pulang ]::",param);
        }
    }//GEN-LAST:event_MnSuratKontrolResume2ActionPerformed

    private void BtnaddKelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnaddKelActionPerformed
       Keluarga.setText(Sequel.cariIsi("SELECT surat_persetujuan_umum_customrsms.nama_pj from surat_persetujuan_umum_customrsms WHERE surat_persetujuan_umum_customrsms.no_rawat='"+TNoRw.getText()+"' ORDER BY surat_persetujuan_umum_customrsms.no_surat desc limit 1"));
    }//GEN-LAST:event_BtnaddKelActionPerformed

    private void BtnaddKelKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_BtnaddKelKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_SPACE){
            BtnCariActionPerformed(null);
        }else{
            Valid.pindah(evt, TCari, BtnAll);
        }
    }//GEN-LAST:event_BtnaddKelKeyPressed

    private void MnInputDokterKontrol1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MnInputDokterKontrol1ActionPerformed
       if(TNoRw.getText().trim().equals("")){
            JOptionPane.showMessageDialog(null,"Maaf, Silahkan anda pilih dulu pasien...!!!");
            TCari.requestFocus();
        }else{
            kontrol.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            kontrol.setLocationRelativeTo(internalFrame1);
            kontrol.isCek();
            kontrol.setNoRm(TNoRw.getText(),TNoRM.getText(),TPasien.getText());
            kontrol.tampil();
            kontrol.setVisible(true);
        }
    }//GEN-LAST:event_MnInputDokterKontrol1ActionPerformed

    private void jPopupMenu3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPopupMenu3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jPopupMenu3MouseClicked

    private void BtnDokter23ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDokter23ActionPerformed
         if(TNoRw.getText().equals("")&&TNoRM.getText().equals("")){
            JOptionPane.showMessageDialog(null,"Pasien masih kosong...!!!");
        }else{
            cariplan.setNoRawat(TNoRw.getText());
            cariplan.tampil();
            cariplan.setSize(internalFrame1.getWidth()-20,internalFrame1.getHeight()-20);
            cariplan.setLocationRelativeTo(internalFrame1);
            cariplan.setVisible(true);
        }
    }//GEN-LAST:event_BtnDokter23ActionPerformed

    /**
    * @param args the command line arguments
    */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            RMDataResumePasienRanapPerawatCustom dialog = new RMDataResumePasienRanapPerawatCustom(new javax.swing.JFrame(), true);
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
    private widget.TextArea Aktifitas;
    private widget.TextArea BerkasPulang;
    private widget.Button BtnAll;
    private widget.Button BtnBatal;
    private widget.Button BtnCari;
    private widget.Button BtnDokter;
    private widget.Button BtnDokter16;
    private widget.Button BtnDokter19;
    private widget.Button BtnDokter20;
    private widget.Button BtnDokter21;
    private widget.Button BtnDokter22;
    private widget.Button BtnDokter23;
    private widget.Button BtnDokter5;
    private widget.Button BtnEdit;
    private widget.Button BtnHapus;
    private widget.Button BtnKeluar;
    private widget.Button BtnPetugas;
    private widget.Button BtnSimpan;
    private widget.Button BtnaddKel;
    private widget.TextBox CaraBayar;
    private widget.CekBox ChkInput;
    private widget.Tanggal DTPCari1;
    private widget.Tanggal DTPCari2;
    private widget.TextBox DiagnosaAwal;
    private widget.TextBox DiagnosaKeluar;
    private widget.TextArea Diet;
    private widget.PanelBiasa FormInput;
    private widget.TextBox JamKeluar;
    private widget.TextBox JamMasuk;
    private widget.TextBox KdPj;
    private widget.TextBox KdRuang;
    private widget.TextBox Keluar;
    private widget.TextBox Keluarga;
    private widget.TextBox KodeDokter;
    private widget.TextBox KodePetugas;
    private widget.Label LCount;
    private widget.TextBox Masuk;
    private javax.swing.JMenuItem MnInputDokterKontrol;
    private javax.swing.JMenuItem MnInputDokterKontrol1;
    private javax.swing.JMenuItem MnInputDokterKontrol2;
    private javax.swing.JMenuItem MnSuratKontrolResume;
    private javax.swing.JMenuItem MnSuratKontrolResume2;
    private widget.TextBox NamaDokter;
    private widget.TextBox NamaPetugas;
    private widget.TextBox NmRuang;
    private widget.TextArea ObatPulang;
    private javax.swing.JPanel PanelInput;
    private widget.TextArea PemeriksaanFisik;
    private widget.TextArea Penyakit;
    private widget.ScrollPane Scroll;
    private widget.ScrollPane Scroll1;
    private widget.TextBox TCari;
    private widget.TextBox TNoRM;
    private widget.TextBox TNoRw;
    private widget.TextBox TPasien;
    private javax.swing.JTabbedPane TabRawat1;
    private widget.TextArea TindakanSelamaDiRS;
    private widget.InternalFrame internalFrame1;
    private widget.Label jLabel12;
    private widget.Label jLabel13;
    private widget.Label jLabel14;
    private widget.Label jLabel15;
    private widget.Label jLabel16;
    private widget.Label jLabel17;
    private widget.Label jLabel18;
    private widget.Label jLabel19;
    private widget.Label jLabel20;
    private widget.Label jLabel21;
    private widget.Label jLabel22;
    private widget.Label jLabel23;
    private widget.Label jLabel24;
    private widget.Label jLabel25;
    private widget.Label jLabel26;
    private widget.Label jLabel27;
    private widget.Label jLabel28;
    private widget.Label jLabel46;
    private widget.Label jLabel5;
    private widget.Label jLabel6;
    private widget.Label jLabel7;
    private widget.Label jLabel8;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JPopupMenu jPopupMenu2;
    private javax.swing.JPopupMenu jPopupMenu3;
    private widget.Label label14;
    private widget.Label label15;
    private widget.panelisi panelGlass8;
    private widget.panelisi panelGlass9;
    private widget.ScrollPane scrollInput;
    private widget.ScrollPane scrollPane10;
    private widget.ScrollPane scrollPane11;
    private widget.ScrollPane scrollPane12;
    private widget.ScrollPane scrollPane3;
    private widget.ScrollPane scrollPane7;
    private widget.ScrollPane scrollPane8;
    private widget.ScrollPane scrollPane9;
    private widget.Table tbObat;
    private widget.Table tbObat2;
    // End of variables declaration//GEN-END:variables

    public void tampil() {
        Valid.tabelKosong(tabMode);
        try{
            ps=koneksi.prepareStatement(
                   "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,resume_pasien_ranap_keperawat_customrsms.kd_dokter,dokter.nm_dokter, " +
                    "resume_pasien_ranap_keperawat_customrsms.nip,petugas.nama,reg_periksa.tgl_registrasi,reg_periksa.jam_reg, " +
                    "resume_pasien_ranap_keperawat_customrsms.diagnosa_awal," +
                    "resume_pasien_ranap_keperawat_customrsms.diagnosa_keluar, " +
                    "resume_pasien_ranap_keperawat_customrsms.nm_keluarga, " +
                    "resume_pasien_ranap_keperawat_customrsms.keadaan_pulang, " +
                    "resume_pasien_ranap_keperawat_customrsms.tidakan_perawatan, "+
                    "resume_pasien_ranap_keperawat_customrsms.penyakit,resume_pasien_ranap_keperawat_customrsms.diet,"+
                    "resume_pasien_ranap_keperawat_customrsms.aktifitas,resume_pasien_ranap_keperawat_customrsms.obat_pulang,"+
                    "resume_pasien_ranap_keperawat_customrsms.bawa_pulang,reg_periksa.kd_pj,penjab.png_jawab from resume_pasien_ranap_keperawat_customrsms inner join reg_periksa on resume_pasien_ranap_keperawat_customrsms.no_rawat=reg_periksa.no_rawat " +
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                    "inner join dokter on resume_pasien_ranap_keperawat_customrsms.kd_dokter=dokter.kd_dokter " +
                    "inner join petugas on resume_pasien_ranap_keperawat_customrsms.nip=petugas.nip " +
                    "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj where reg_periksa.tgl_registrasi between ? and ?" +
                    (TCari.getText().trim().equals("")?"":"and (reg_periksa.no_rkm_medis like ? or pasien.nm_pasien like ? or resume_pasien_ranap_keperawat_customrsms.kd_dokter like ? or "+
                    "dokter.nm_dokter like ? or reg_periksa.no_rawat like ? )")+
                    "order by reg_periksa.tgl_registrasi,reg_periksa.status_lanjut");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }

                rs=ps.executeQuery();
                while(rs.next()){
                    kodekamar="";namakamar="";tglkeluar="";jamkeluar="";
                    ps2=koneksi.prepareStatement(
                        "select if(kamar_inap.tgl_keluar='0000-00-00',current_date(),kamar_inap.tgl_keluar) as tgl_keluar,"+
                        "if(kamar_inap.jam_keluar='00:00:00',current_time(),kamar_inap.jam_keluar) as jam_keluar,kamar_inap.kd_kamar,bangsal.nm_bangsal "+
                        "from kamar_inap inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                        "where kamar_inap.no_rawat=? order by kamar_inap.tgl_keluar desc,kamar_inap.jam_keluar desc limit 1");
                    try {
                        ps2.setString(1,rs.getString("no_rawat"));
                        rs2=ps2.executeQuery();
                        if(rs2.next()){
                            kodekamar=rs2.getString("kd_kamar");
                            namakamar=rs2.getString("nm_bangsal");
                            tglkeluar=rs2.getString("tgl_keluar");
                            jamkeluar=rs2.getString("jam_keluar");
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                    
                    tabMode.addRow(new String[]{
                        rs.getString("no_rawat"),
                        rs.getString("no_rkm_medis"),
                        rs.getString("nm_pasien"),
                        rs.getString("kd_dokter"),
                        rs.getString("nm_dokter"),
                        rs.getString("nip"),
                        rs.getString("nama"),
                        kodekamar,
                        namakamar,
                        rs.getString("tgl_registrasi"),
                        rs.getString("jam_reg"),
                        tglkeluar,
                        jamkeluar,
                        rs.getString("diagnosa_awal"),
                        rs.getString("diagnosa_keluar"),
                        rs.getString("keadaan_pulang"),
                        rs.getString("tidakan_perawatan"),
                        rs.getString("penyakit"),
                        rs.getString("diet"),
                        rs.getString("aktifitas"),
                        rs.getString("obat_pulang"),
                        rs.getString("bawa_pulang"),
                        rs.getString("nm_keluarga"),
                        rs.getString("kd_pj"),
                        rs.getString("png_jawab"),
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
    
    public void tampil2(){
          Valid.tabelKosong(tabMode2);
        try{
            ps=koneksi.prepareStatement(
                   "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,resume_pasien_ranap_keperawat_customrsms.kd_dokter,dokter.nm_dokter, " +
                    "resume_pasien_ranap_keperawat_customrsms.nip,petugas.nama,reg_periksa.tgl_registrasi,reg_periksa.jam_reg, " +
                    "resume_pasien_ranap_keperawat_customrsms.diagnosa_awal," +
                    "resume_pasien_ranap_keperawat_customrsms.diagnosa_keluar, " +
                    "resume_pasien_ranap_keperawat_customrsms.nm_keluarga, " +
                    "resume_pasien_ranap_keperawat_customrsms.keadaan_pulang, " +
                    "resume_pasien_ranap_keperawat_customrsms.tidakan_perawatan, "+
                    "resume_pasien_ranap_keperawat_customrsms.penyakit,resume_pasien_ranap_keperawat_customrsms.diet,"+
                    "resume_pasien_ranap_keperawat_customrsms.aktifitas,resume_pasien_ranap_keperawat_customrsms.obat_pulang,"+
                    "resume_pasien_ranap_keperawat_customrsms.bawa_pulang,reg_periksa.kd_pj,penjab.png_jawab from resume_pasien_ranap_keperawat_customrsms inner join reg_periksa on resume_pasien_ranap_keperawat_customrsms.no_rawat=reg_periksa.no_rawat " +
                    "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                    "inner join dokter on resume_pasien_ranap_keperawat_customrsms.kd_dokter=dokter.kd_dokter " +
                    "inner join petugas on resume_pasien_ranap_keperawat_customrsms.nip=petugas.nip " +
                    "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj inner join ranap_gabung on reg_periksa.no_rawat=ranap_gabung.no_rawat2 where reg_periksa.tgl_registrasi between ? and ?" +
                    (TCari.getText().trim().equals("")?"":"and (reg_periksa.no_rkm_medis like ? or pasien.nm_pasien like ? or resume_pasien_ranap_keperawat_customrsms.kd_dokter like ? or "+
                    "dokter.nm_dokter like ? or reg_periksa.no_rawat like ? )")+
                    "order by reg_periksa.tgl_registrasi,reg_periksa.status_lanjut");
            try {
                ps.setString(1,Valid.SetTgl(DTPCari1.getSelectedItem()+""));
                ps.setString(2,Valid.SetTgl(DTPCari2.getSelectedItem()+""));
                if(!TCari.getText().trim().equals("")){
                    ps.setString(3,"%"+TCari.getText()+"%");
                    ps.setString(4,"%"+TCari.getText()+"%");
                    ps.setString(5,"%"+TCari.getText()+"%");
                    ps.setString(6,"%"+TCari.getText()+"%");
                    ps.setString(7,"%"+TCari.getText()+"%");
                }

                rs=ps.executeQuery();
                while(rs.next()){
                    kodekamar="";namakamar="";tglkeluar="";jamkeluar="";
                    ps2=koneksi.prepareStatement(
                        "select if(kamar_inap.tgl_keluar='0000-00-00',current_date(),kamar_inap.tgl_keluar) as tgl_keluar, " +
                        "if(kamar_inap.jam_keluar='00:00:00',current_time(),kamar_inap.jam_keluar) as jam_keluar," +
                        "kamar_inap.kd_kamar,bangsal.nm_bangsal from kamar_inap inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal " +
                        "inner join ranap_gabung on kamar_inap.no_rawat=ranap_gabung.no_rawat where ranap_gabung.no_rawat2=? order by kamar_inap.tgl_keluar desc,kamar_inap.jam_keluar desc limit 1");
                    try {
                        ps2.setString(1,rs.getString("no_rawat"));
                        rs2=ps2.executeQuery();
                        if(rs2.next()){
                            kodekamar=rs2.getString("kd_kamar");
                            namakamar=rs2.getString("nm_bangsal");
                            tglkeluar=rs2.getString("tgl_keluar");
                            jamkeluar=rs2.getString("jam_keluar");
                        }
                    } catch (Exception e) {
                        System.out.println("Notif : "+e);
                    } finally{
                        if(rs2!=null){
                            rs2.close();
                        }
                        if(ps2!=null){
                            ps2.close();
                        }
                    }
                    
                    tabMode2.addRow(new String[]{
                        rs.getString("no_rawat"),
                        rs.getString("no_rkm_medis"),
                        rs.getString("nm_pasien"),
                        rs.getString("kd_dokter"),
                        rs.getString("nm_dokter"),
                        rs.getString("nip"),
                        rs.getString("nama"),
                        kodekamar,
                        namakamar,
                        rs.getString("tgl_registrasi"),
                        rs.getString("jam_reg"),
                        tglkeluar,
                        jamkeluar,
                        rs.getString("diagnosa_awal"),
                        rs.getString("diagnosa_keluar"),
                        rs.getString("keadaan_pulang"),
                        rs.getString("tidakan_perawatan"),
                        rs.getString("penyakit"),
                        rs.getString("diet"),
                        rs.getString("aktifitas"),
                        rs.getString("obat_pulang"),
                        rs.getString("bawa_pulang"),
                        rs.getString("nm_keluarga"),
                        rs.getString("kd_pj"),
                        rs.getString("png_jawab"),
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
        LCount.setText(""+tabMode2.getRowCount());
    }

    public void emptTeks() {
        DiagnosaAwal.requestFocus();
        DiagnosaKeluar.setText("");
        Keluarga.setText("");
        PemeriksaanFisik.setText("");
        TindakanSelamaDiRS.setText("");     
        Penyakit.setText("");
        Diet.setText("");
        Aktifitas.setText("");
        ObatPulang.setText("");
        BerkasPulang.setText(""); 
    } 

    private void getData() {
        if(tbObat.getSelectedRow()!= -1){
            TNoRw.setText(tbObat.getValueAt(tbObat.getSelectedRow(),0).toString());  
            TNoRM.setText(tbObat.getValueAt(tbObat.getSelectedRow(),1).toString());  
            TPasien.setText(tbObat.getValueAt(tbObat.getSelectedRow(),2).toString());
            KodeDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),3).toString());
            NamaDokter.setText(tbObat.getValueAt(tbObat.getSelectedRow(),4).toString());
//            KodePetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),5).toString());  
//            NamaPetugas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),6).toString());
            
            KdRuang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),7).toString());  
            NmRuang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),8).toString());  
            Masuk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),9).toString());  
            JamMasuk.setText(tbObat.getValueAt(tbObat.getSelectedRow(),10).toString());  
            Keluar.setText(tbObat.getValueAt(tbObat.getSelectedRow(),11).toString());  
            JamKeluar.setText(tbObat.getValueAt(tbObat.getSelectedRow(),12).toString());
            
            DiagnosaAwal.setText(tbObat.getValueAt(tbObat.getSelectedRow(),13).toString());  
            DiagnosaKeluar.setText(tbObat.getValueAt(tbObat.getSelectedRow(),14).toString());
            PemeriksaanFisik.setText(tbObat.getValueAt(tbObat.getSelectedRow(),15).toString());  
            TindakanSelamaDiRS.setText(tbObat.getValueAt(tbObat.getSelectedRow(),16).toString());
            Penyakit.setText(tbObat.getValueAt(tbObat.getSelectedRow(),17).toString());
            Diet.setText(tbObat.getValueAt(tbObat.getSelectedRow(),18).toString());
            Aktifitas.setText(tbObat.getValueAt(tbObat.getSelectedRow(),19).toString());
            ObatPulang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),20).toString());
            BerkasPulang.setText(tbObat.getValueAt(tbObat.getSelectedRow(),21).toString());
            Keluarga.setText(tbObat.getValueAt(tbObat.getSelectedRow(),22).toString());
            
            KdPj.setText(tbObat.getValueAt(tbObat.getSelectedRow(),23).toString());     
            CaraBayar.setText(tbObat.getValueAt(tbObat.getSelectedRow(),24).toString());
        }
    }
    
    private void getDataBayi(){
        if(tbObat2.getSelectedRow()!= -1){
            TNoRw.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),0).toString());  
            TNoRM.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),1).toString());  
            TPasien.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),2).toString());
            KodeDokter.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),3).toString());
            NamaDokter.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),4).toString());
            //KodePetugas.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),5).toString());  
            //NamaPetugas.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),6).toString());

            KdRuang.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),7).toString());  
            NmRuang.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),8).toString());  
            Masuk.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),9).toString());  
            JamMasuk.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),10).toString());  
            Keluar.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),11).toString());  
            JamKeluar.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),12).toString());

            DiagnosaAwal.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),13).toString());  
            DiagnosaKeluar.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),14).toString());
            PemeriksaanFisik.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),15).toString());  
            TindakanSelamaDiRS.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),16).toString());
            Penyakit.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),17).toString());
            Diet.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),18).toString());
            Aktifitas.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),19).toString());
            ObatPulang.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),20).toString());
            BerkasPulang.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),21).toString());
            Keluarga.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),22).toString());

            KdPj.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),23).toString());     
            CaraBayar.setText(tbObat2.getValueAt(tbObat2.getSelectedRow(),24).toString());
        }
    }
    
    private void isRawat() {
        try {
            ps=koneksi.prepareStatement(
                    "select reg_periksa.no_rkm_medis,pasien.nm_pasien,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,"+
                    "reg_periksa.kd_dokter,dokter.nm_dokter,reg_periksa.kd_pj,penjab.png_jawab,"+
                    "if(kamar_inap.tgl_keluar='0000-00-00',current_date(),kamar_inap.tgl_keluar) as tgl_keluar,"+
                    "if(kamar_inap.jam_keluar='00:00:00',current_time(),kamar_inap.jam_keluar) as jam_keluar,"+
                    "kamar_inap.diagnosa_awal,kamar_inap.kd_kamar,bangsal.nm_bangsal from reg_periksa "+
                    "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis "+
                    "inner join dokter on dokter.kd_dokter=reg_periksa.kd_dokter "+
                    "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj "+
                    "inner join kamar_inap on kamar_inap.no_rawat=reg_periksa.no_rawat "+
                    "inner join kamar on kamar_inap.kd_kamar=kamar.kd_kamar "+
                    "inner join bangsal on kamar.kd_bangsal=bangsal.kd_bangsal "+
                    "where reg_periksa.no_rawat=? order by kamar_inap.tgl_keluar desc,kamar_inap.jam_keluar desc limit 1");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    Masuk.setText(rs.getString("tgl_registrasi"));
                    JamMasuk.setText(rs.getString("jam_reg"));
                    Keluar.setText(rs.getString("tgl_keluar"));
                    JamKeluar.setText(rs.getString("jam_keluar"));
                    DiagnosaAwal.setText(rs.getString("diagnosa_awal"));
                    KdPj.setText(rs.getString("kd_pj"));
                    CaraBayar.setText(rs.getString("png_jawab"));
                    KdRuang.setText(rs.getString("kd_kamar"));
                    NmRuang.setText(rs.getString("nm_bangsal"));
                    KodeDokter.setText(rs.getString("kd_dokter"));
                    NamaDokter.setText(rs.getString("nm_dokter"));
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
    
    private void isRawat2(){
        try {
            ps=koneksi.prepareStatement("select reg_periksa.no_rkm_medis,pasien.nm_pasien,reg_periksa.tgl_registrasi,reg_periksa.jam_reg, " +
                        "reg_periksa.kd_dokter,dokter.nm_dokter,reg_periksa.kd_pj,penjab.png_jawab from reg_periksa " +
                        "inner join pasien on pasien.no_rkm_medis=reg_periksa.no_rkm_medis " +
                        "inner join dokter on dokter.kd_dokter=reg_periksa.kd_dokter " +
                        "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj where reg_periksa.no_rawat=?");
            try {
                ps.setString(1,TNoRw.getText());
                rs=ps.executeQuery();
                if(rs.next()){
                    DTPCari1.setDate(rs.getDate("tgl_registrasi"));
                    TNoRM.setText(rs.getString("no_rkm_medis"));
                    TPasien.setText(rs.getString("nm_pasien"));
                    Masuk.setText(rs.getString("tgl_registrasi"));
                    JamMasuk.setText(rs.getString("jam_reg"));
//                    Keluar.setText(rs.getString("tgl_keluar"));
//                    JamKeluar.setText(rs.getString("jam_keluar"));
                    //DiagnosaAwal.setText(rs.getString("diagnosa_awal"));
                    KdPj.setText(rs.getString("kd_pj"));
                    CaraBayar.setText(rs.getString("png_jawab"));
                    //KdRuang.setText(rs.getString("kd_kamar"));
                    //NmRuang.setText(rs.getString("nm_bangsal"));
                    KodeDokter.setText(rs.getString("kd_dokter"));
                    NamaDokter.setText(rs.getString("nm_dokter"));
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
    
    public void setNoRm(String norwt, Date tgl2) {
        TNoRw.setText(norwt);
        TCari.setText(norwt);
        DTPCari2.setDate(tgl2);    
        isRawat(); 
        isRawat2();
        ChkInput.setSelected(true);
        isForm();
        Keluarga.setText(Sequel.cariIsi("SELECT surat_persetujuan_umum_customrsms.nama_pj from surat_persetujuan_umum_customrsms WHERE surat_persetujuan_umum_customrsms.no_rawat='"+norwt+"' ORDER BY surat_persetujuan_umum_customrsms.no_surat desc limit 1"));
    }
    
    private void isForm(){
        if(ChkInput.isSelected()==true){
            ChkInput.setVisible(false);
            PanelInput.setPreferredSize(new Dimension(WIDTH,this.getHeight()-230));
            scrollInput.setVisible(true);      
            ChkInput.setVisible(true);
        }else if(ChkInput.isSelected()==false){           
            ChkInput.setVisible(false);            
            PanelInput.setPreferredSize(new Dimension(WIDTH,20));
            scrollInput.setVisible(false);      
            ChkInput.setVisible(true);
        }
    }
    
    public void isCek(){
        BtnSimpan.setEnabled(akses.getpenilaian_awal_keperawatan_ranap());
        BtnHapus.setEnabled(akses.getpenilaian_awal_keperawatan_ranap());
        BtnEdit.setEnabled(akses.getpenilaian_awal_keperawatan_ranap());

        if(akses.getjml2()>=1){
            KodePetugas.setEditable(false);
            //BtnPetugas.setEnabled(false);
            KodePetugas.setText(akses.getkode());
            NamaPetugas.setText(caripetugas.tampil3(KodePetugas.getText()));
            if(NamaPetugas.getText().equals("")){
                KodePetugas.setText("");
                JOptionPane.showMessageDialog(null,"User login bukan petugas...!!");
            }
        }            
    }

    private void ganti() {
        if(Sequel.mengedittf("resume_pasien_ranap_keperawat_customrsms",
                "no_rawat=?",
                "no_rawat=?,"
                + "kd_dokter=?,"
                + "nip=?,"
                + "diagnosa_awal=?,"
                + "diagnosa_keluar=?,"
                + "nm_keluarga=?,"
                + "keadaan_pulang=?,"
                + "tidakan_perawatan=?,"
                + "penyakit=?,"
                + "diet=?,"
                + "aktifitas=?,"
                + "obat_pulang=?,"
                + "bawa_pulang=?"
                ,14,new String[]{
                TNoRw.getText(),
                KodeDokter.getText(),
                KodePetugas.getText(),
                DiagnosaAwal.getText(),
                DiagnosaKeluar.getText(),
                Keluarga.getText(),
                PemeriksaanFisik.getText(),
                TindakanSelamaDiRS.getText(),
                Penyakit.getText(),
                Diet.getText(),
                Aktifitas.getText(),
                ObatPulang.getText(),
                BerkasPulang.getText(),
                tbObat.getValueAt(tbObat.getSelectedRow(),0).toString(),
              
                })==true){
                    
                   tbObat.setValueAt(TNoRw.getText(),tbObat.getSelectedRow(),0);
                   tbObat.setValueAt(TNoRM.getText(),tbObat.getSelectedRow(),1);
                   tbObat.setValueAt(TPasien.getText(),tbObat.getSelectedRow(),2);
                   tbObat.setValueAt(KodeDokter.getText(),tbObat.getSelectedRow(),3);
                   tbObat.setValueAt(NamaDokter.getText(),tbObat.getSelectedRow(),4);
                   tbObat.setValueAt(KodePetugas.getText(),tbObat.getSelectedRow(),5);
                   tbObat.setValueAt(NamaPetugas.getText(),tbObat.getSelectedRow(),6);
                   tbObat.setValueAt(KdRuang.getText(),tbObat.getSelectedRow(),7);
                   tbObat.setValueAt(NmRuang.getText(),tbObat.getSelectedRow(),8);
                   tbObat.setValueAt(Masuk.getText(),tbObat.getSelectedRow(),9);
                   tbObat.setValueAt(JamMasuk.getText(),tbObat.getSelectedRow(),10);
                   tbObat.setValueAt(Keluar.getText(),tbObat.getSelectedRow(),11);
                   tbObat.setValueAt(JamKeluar.getText(),tbObat.getSelectedRow(),12);
                   tbObat.setValueAt(DiagnosaAwal.getText(),tbObat.getSelectedRow(),13);
                   tbObat.setValueAt(DiagnosaKeluar.getText(),tbObat.getSelectedRow(),14);
                   tbObat.setValueAt(PemeriksaanFisik.getText(),tbObat.getSelectedRow(),15);
                   tbObat.setValueAt(TindakanSelamaDiRS.getText(),tbObat.getSelectedRow(),16);
                   tbObat.setValueAt(Penyakit.getText(),tbObat.getSelectedRow(),17);
                   tbObat.setValueAt(Diet.getText(),tbObat.getSelectedRow(),18);
                   tbObat.setValueAt(Aktifitas.getText(),tbObat.getSelectedRow(),19);
                   tbObat.setValueAt(ObatPulang.getText(),tbObat.getSelectedRow(),20);
                   tbObat.setValueAt(BerkasPulang.getText(),tbObat.getSelectedRow(),21);
                   tbObat.setValueAt(Keluarga.getText(),tbObat.getSelectedRow(),22);
                   tbObat.setValueAt(KdPj.getText(),tbObat.getSelectedRow(),23);
                   tbObat.setValueAt(CaraBayar.getText(),tbObat.getSelectedRow(),24);
                   emptTeks();
            }
    }
    
    private void gantibayi() {
        if(Sequel.mengedittf("resume_pasien_ranap_keperawat_customrsms",
                "no_rawat=?",
                "no_rawat=?,"
                + "kd_dokter=?,"
                + "nip=?,"
                + "diagnosa_awal=?,"
                + "diagnosa_keluar=?,"
                + "nm_keluarga=?,"
                + "keadaan_pulang=?,"
                + "tidakan_perawatan=?,"
                + "penyakit=?,"
                + "diet=?,"
                + "aktifitas=?,"
                + "obat_pulang=?,"
                + "bawa_pulang=?"
                ,14,new String[]{
                TNoRw.getText(),
                KodeDokter.getText(),
                KodePetugas.getText(),
                DiagnosaAwal.getText(),
                DiagnosaKeluar.getText(),
                Keluarga.getText(),
                PemeriksaanFisik.getText(),
                TindakanSelamaDiRS.getText(),
                Penyakit.getText(),
                Diet.getText(),
                Aktifitas.getText(),
                ObatPulang.getText(),
                BerkasPulang.getText(),
                tbObat2.getValueAt(tbObat2.getSelectedRow(),0).toString(),
                })==true){
                   tbObat2.setValueAt(TNoRw.getText(),tbObat2.getSelectedRow(),0);
                   tbObat2.setValueAt(TNoRM.getText(),tbObat2.getSelectedRow(),1);
                   tbObat2.setValueAt(TPasien.getText(),tbObat2.getSelectedRow(),2);
                   tbObat2.setValueAt(KodeDokter.getText(),tbObat2.getSelectedRow(),3);
                   tbObat2.setValueAt(NamaDokter.getText(),tbObat2.getSelectedRow(),4);
                   tbObat2.setValueAt(KodePetugas.getText(),tbObat2.getSelectedRow(),5);
                   tbObat2.setValueAt(NamaPetugas.getText(),tbObat2.getSelectedRow(),6);
                   tbObat2.setValueAt(KdRuang.getText(),tbObat2.getSelectedRow(),7);
                   tbObat2.setValueAt(NmRuang.getText(),tbObat2.getSelectedRow(),8);
                   tbObat2.setValueAt(Masuk.getText(),tbObat2.getSelectedRow(),9);
                   tbObat2.setValueAt(JamMasuk.getText(),tbObat2.getSelectedRow(),10);
                   tbObat2.setValueAt(Keluar.getText(),tbObat2.getSelectedRow(),11);
                   tbObat2.setValueAt(JamKeluar.getText(),tbObat2.getSelectedRow(),12);
                   tbObat2.setValueAt(DiagnosaAwal.getText(),tbObat2.getSelectedRow(),13);
                   tbObat2.setValueAt(DiagnosaKeluar.getText(),tbObat2.getSelectedRow(),14);
                   tbObat2.setValueAt(PemeriksaanFisik.getText(),tbObat2.getSelectedRow(),15);
                   tbObat2.setValueAt(TindakanSelamaDiRS.getText(),tbObat2.getSelectedRow(),16);
                   tbObat2.setValueAt(Penyakit.getText(),tbObat2.getSelectedRow(),17);
                   tbObat2.setValueAt(Diet.getText(),tbObat2.getSelectedRow(),18);
                   tbObat2.setValueAt(Aktifitas.getText(),tbObat2.getSelectedRow(),19);
                   tbObat2.setValueAt(ObatPulang.getText(),tbObat2.getSelectedRow(),20);
                   tbObat2.setValueAt(BerkasPulang.getText(),tbObat2.getSelectedRow(),21);
                   tbObat2.setValueAt(Keluarga.getText(),tbObat2.getSelectedRow(),22);
                   tbObat2.setValueAt(KdPj.getText(),tbObat2.getSelectedRow(),23);
                   tbObat2.setValueAt(CaraBayar.getText(),tbObat2.getSelectedRow(),24);
                   emptTeks();
            }
    }

    private void hapus() {
        if(Sequel.queryu2tf("delete from resume_pasien_ranap_keperawat_customrsms where no_rawat=?",1,new String[]{
            tbObat.getValueAt(tbObat.getSelectedRow(),0).toString()
        })==true){
            tabMode.removeRow(tbObat.getSelectedRow());
            LCount.setText(""+tabMode.getRowCount());
            emptTeks();
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }
    
    private void hapusbayi() {
        if(Sequel.queryu2tf("delete from resume_pasien_ranap_keperawat_customrsms where no_rawat=?",1,new String[]{
            tbObat2.getValueAt(tbObat2.getSelectedRow(),0).toString()
        })==true){
            tabMode2.removeRow(tbObat2.getSelectedRow());
            LCount.setText(""+tabMode2.getRowCount());
            emptTeks();
        }else{
            JOptionPane.showMessageDialog(null,"Gagal menghapus..!!");
        }
    }
    
    public void TabBayi(String tampil){
        if(tampil.equals("yes")){
           resumbayi = "yes";
           TabRawat1.remove(Scroll);
        }else{
            resumbayi = "no";
           TabRawat1.remove(Scroll1);
        }
    }

    
}
