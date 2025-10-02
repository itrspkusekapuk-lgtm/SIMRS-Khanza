private void menampilkanAsuhanKeperawatanRawatInapAnak(String norawat) {
    try {
        if (chkAsuhanKeperawatanRanapAnak.isSelected() == true) {
            try {
                rs2 = koneksi.prepareStatement(
                        "select penilaian_awal_keperawatan_ranap_anak_customrsms.tanggal,penilaian_awal_keperawatan_ranap_anak_customrsms.informasi,penilaian_awal_keperawatan_ranap_anak_customrsms.ket_informasi,penilaian_awal_keperawatan_ranap_anak_customrsms.tiba_diruang_rawat,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.kasus_trauma,penilaian_awal_keperawatan_ranap_anak_customrsms.cara_masuk,penilaian_awal_keperawatan_ranap_anak_customrsms.rps,penilaian_awal_keperawatan_ranap_anak_customrsms.rpd,penilaian_awal_keperawatan_ranap_anak_customrsms.rpk,penilaian_awal_keperawatan_ranap_anak_customrsms.rpo,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_pembedahan,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_dirawat_dirs,penilaian_awal_keperawatan_ranap_anak_customrsms.alat_bantu_dipakai,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_kehamilan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_kehamilan_perkiraan,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_tranfusi,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_alergi,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_merokok,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_merokok_jumlah,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_alkohol,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_alkohol_jumlah,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_narkoba,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_olahraga,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_mental,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_keadaan_umum,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gcs,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_td,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_nadi,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_rr,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_suhu,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_spo2,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_bb,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_tb,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_susunan_kepala,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_susunan_kepala_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_susunan_wajah,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_susunan_wajah_keterangan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_susunan_leher,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_susunan_kejang,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_susunan_kejang_keterangan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_susunan_sensorik,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_kardiovaskuler_denyut_nadi,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_kardiovaskuler_sirkulasi,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_kardiovaskuler_sirkulasi_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_kardiovaskuler_pulsasi,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_respirasi_pola_nafas,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_respirasi_retraksi,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_respirasi_suara_nafas,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_respirasi_volume_pernafasan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_respirasi_jenis_pernafasan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_respirasi_jenis_pernafasan_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_respirasi_irama_nafas,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_respirasi_batuk,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_mulut,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_mulut_keterangan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_gigi,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_gigi_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_lidah,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_lidah_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_tenggorokan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_tenggorokan_keterangan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_abdomen,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_abdomen_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_peistatik_usus,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_gastrointestinal_anus,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_neurologi_pengelihatan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_neurologi_pengelihatan_keterangan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_neurologi_alat_bantu_penglihatan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_neurologi_pendengaran,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_neurologi_bicara,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_neurologi_bicara_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_neurologi_sensorik,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_neurologi_motorik,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_neurologi_kekuatan_otot,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_integument_warnakulit,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_integument_turgor,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_integument_kulit,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_integument_dekubitas,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_muskuloskletal_pergerakan_sendi,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_muskuloskletal_kekauatan_otot,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_muskuloskletal_nyeri_sendi,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_muskuloskletal_nyeri_sendi_keterangan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_muskuloskletal_oedema,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_muskuloskletal_oedema_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_muskuloskletal_fraktur,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_muskuloskletal_fraktur_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_eliminasi_bab_frekuensi_jumlah,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_eliminasi_bab_frekuensi_durasi,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_eliminasi_bab_konsistensi,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_eliminasi_bab_warna,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_eliminasi_bak_frekuensi_jumlah,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_eliminasi_bak_frekuensi_durasi,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_eliminasi_bak_warna,penilaian_awal_keperawatan_ranap_anak_customrsms.pemeriksaan_eliminasi_bak_lainlain,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pola_aktifitas_makanminum,penilaian_awal_keperawatan_ranap_anak_customrsms.pola_aktifitas_mandi,penilaian_awal_keperawatan_ranap_anak_customrsms.pola_aktifitas_eliminasi,penilaian_awal_keperawatan_ranap_anak_customrsms.pola_aktifitas_berpakaian,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pola_aktifitas_berpindah,penilaian_awal_keperawatan_ranap_anak_customrsms.pola_nutrisi_frekuesi_makan,penilaian_awal_keperawatan_ranap_anak_customrsms.pola_nutrisi_jenis_makanan,penilaian_awal_keperawatan_ranap_anak_customrsms.pola_nutrisi_porsi_makan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pola_tidur_lama_tidur,penilaian_awal_keperawatan_ranap_anak_customrsms.pola_tidur_gangguan,penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_kemampuan_sehari,penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_aktifitas,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_berjalan,penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_berjalan_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_ambulasi,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_ekstrimitas_atas,penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_ekstrimitas_atas_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_ekstrimitas_bawah,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_ekstrimitas_bawah_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_menggenggam,penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_menggenggam_keterangan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_koordinasi,penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_koordinasi_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.pengkajian_fungsi_kesimpulan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_kondisi_psiko,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_gangguan_jiwa,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_perilaku,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_perilaku_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_hubungan_keluarga,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_tinggal,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_tinggal_keterangan,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_nilai_kepercayaan,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_nilai_kepercayaan_keterangan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_pendidikan_pj,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_edukasi_diberikan,penilaian_awal_keperawatan_ranap_anak_customrsms.riwayat_psiko_edukasi_diberikan_keterangan,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri,penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_penyebab,penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_ket_penyebab,penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_kualitas,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_ket_kualitas,penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_lokasi,penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_menyebar,penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_skala,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_waktu,penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_hilang,penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_ket_hilang,penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_diberitahukan_dokter,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_nyeri_jam_diberitahukan_dokter,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_skala1," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_nilai1," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_skala2," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_nilai2," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_skala3," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_nilai3," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_skala4," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_nilai4," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_skala5," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_nilai5," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_skala6," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_nilai6," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_skala7," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_nilai7," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.penilaian_humptydumpty_totalnilai," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.hasil_skrining," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.saran," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.usiatengkurap," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.usiaduduk," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.usiaberdiri," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.usiagigipertama," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.usiaberjalan," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.usiabicara," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.usiasenyum," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.usiamiring," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.gangguanemosi," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.riwayatsekolah," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.asi," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.alasan_berhenti_asi," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.susu," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.buah," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.makan_padat," +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.skrining_gizi1,penilaian_awal_keperawatan_ranap_anak_customrsms.nilai_gizi1,penilaian_awal_keperawatan_ranap_anak_customrsms.skrining_gizi2,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.nilai_gizi2,penilaian_awal_keperawatan_ranap_anak_customrsms.nilai_total_gizi,penilaian_awal_keperawatan_ranap_anak_customrsms.skrining_gizi_diagnosa_khusus,penilaian_awal_keperawatan_ranap_anak_customrsms.skrining_gizi_ket_diagnosa_khusus,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.skrining_gizi_diketahui_dietisen,penilaian_awal_keperawatan_ranap_anak_customrsms.skrining_gizi_jam_diketahui_dietisen,penilaian_awal_keperawatan_ranap_anak_customrsms.rencana,"
                                +
                                "penilaian_awal_keperawatan_ranap_anak_customrsms.nip1,penilaian_awal_keperawatan_ranap_anak_customrsms.nip2,penilaian_awal_keperawatan_ranap_anak_customrsms.kd_dokter,pengkaji1.nama as pengkaji1,pengkaji2.nama as pengkaji2,dokter.nm_dokter "
                                +
                                "from penilaian_awal_keperawatan_ranap_anak_customrsms inner join petugas as pengkaji1 on penilaian_awal_keperawatan_ranap_anak_customrsms.nip1=pengkaji1.nip "
                                +
                                "inner join petugas as pengkaji2 on penilaian_awal_keperawatan_ranap_anak_customrsms.nip2=pengkaji2.nip "
                                +
                                "inner join dokter on penilaian_awal_keperawatan_ranap_anak_customrsms.kd_dokter=dokter.kd_dokter where penilaian_awal_keperawatan_ranap_anak_customrsms.no_rawat='"
                                + norawat + "'")
                        .executeQuery();
                if (rs2.next()) {
                    htmlContent.append(
                            "<tr class='isi'>" +
                                    "<td valign='top' width='2%'></td>" +
                                    "<td valign='top' width='18%'>Penilaian Awal Keperawatan Rawat Inap Anak PKU</td>" +
                                    "<td valign='top' width='1%' align='center'>:</td>" +
                                    "<td valign='top' width='79%'>" +
                                    "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>");
                    rs2.beforeFirst();
                    while (rs2.next()) {
                        htmlContent.append(
                                "<tr>" +
                                        "<td valign='top'>" +
                                        "YANG MELAKUKAN PENGKAJIAN" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='16%' border='0'>Tanggal</td>" +
                                        "<td width='35%' border='0'>: " + rs2.getString("tanggal") + "</td>" +
                                        "<td width='11%' border='0'>Anamnesis</td>" +
                                        "<td width='38%' border='0'>: " + rs2.getString("informasi")
                                        + (rs2.getString("ket_informasi").equals("") ? ""
                                                : ", " + rs2.getString("ket_informasi"))
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='16%' border='0'>Tiba di Ruang Rawat</td>" +
                                        "<td width='35%' border='0'>: " + rs2.getString("tiba_diruang_rawat") + "</td>"
                                        +
                                        "<td width='11%' border='0'>Cara Masuk</td>" +
                                        "<td width='38%' border='0'>: " + rs2.getString("cara_masuk") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='16%' border='0'>Macam Kasus</td>" +
                                        "<td width='35%' border='0'>: " + rs2.getString("kasus_trauma") + "</td>" +
                                        "<td width='11%' border='0'>Pengkaji 1</td>" +
                                        "<td width='38%' border='0'>: " + rs2.getString("nip1") + " "
                                        + rs2.getString("pengkaji1") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='16%' border='0'>Pengkaji 2</td>" +
                                        "<td width='35%' border='0'>: " + rs2.getString("nip2") + " "
                                        + rs2.getString("pengkaji2") + "</td>" +
                                        "<td width='11%' border='0'>DPJP</td>" +
                                        "<td width='38%' border='0'>: " + rs2.getString("kd_dokter") + " "
                                        + rs2.getString("nm_dokter") + "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "I. RIWAYAT KESEHATAN" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='50%'>Riwayat Penyakit Saat Ini : "
                                        + rs2.getString("rps").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>" +
                                        "<td width='50%'>Riwayat Penyakit Dahulu : "
                                        + rs2.getString("rpd").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='50%'>Riwayat Penyakit Keluarga : "
                                        + rs2.getString("rpk").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>" +
                                        "<td width='50%'>Riwayat Penggunaan Obat : "
                                        + rs2.getString("rpo").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='50%'>Riwayat Pembedahan : " + rs2.getString("riwayat_pembedahan")
                                        + "</td>" +
                                        "<td width='50%'>Riwayat Dirawat Di RS : "
                                        + rs2.getString("riwayat_dirawat_dirs") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='50%'>Alat Bantu Yang Dipakai : "
                                        + rs2.getString("alat_bantu_dipakai") + "</td>" +
                                        "<td width='50%'>Apakah Dalam Keadaan Hamil / Sedang Menyusui : "
                                        + rs2.getString("riwayat_kehamilan")
                                        + (rs2.getString("riwayat_kehamilan_perkiraan").equals("") ? ""
                                                : ", " + rs2.getString("riwayat_kehamilan_perkiraan"))
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='50%'>Riwayat Transfusi Darah : " + rs2.getString("riwayat_tranfusi")
                                        + "</td>" +
                                        "<td width='50%'>Riwayat Alergi : " + rs2.getString("riwayat_alergi") + "</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%' colspan='2'>Kebiasaan : " +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'"
                                        +
                                        "<tr>" +
                                        "<td border='0'>" +
                                        "Merokok : " + rs2.getString("riwayat_merokok")
                                        + (rs2.getString("riwayat_merokok_jumlah").equals("") ? ""
                                                : ", " + rs2.getString("riwayat_merokok_jumlah") + " batang/hari")
                                        + "&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "Alkohol : " + rs2.getString("riwayat_alkohol")
                                        + (rs2.getString("riwayat_alkohol_jumlah").equals("") ? ""
                                                : ", " + rs2.getString("riwayat_alkohol_jumlah") + " gelas/hari")
                                        + "&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "Obat Tidur : " + rs2.getString("riwayat_narkoba") + "&nbsp;&nbsp;&nbsp;&nbsp;"
                                        +
                                        "Olah Raga : " + rs2.getString("riwayat_olahraga") +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "II. PEMERIKSAAN FISIK" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='100%'>" +
                                        "Kesadaran Mental : " + rs2.getString("pemeriksaan_mental")
                                        + "&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "Keadaan Umum : " + rs2.getString("pemeriksaan_keadaan_umum")
                                        + "&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "GCS(E,V,M) : " + rs2.getString("pemeriksaan_gcs") + "&nbsp;&nbsp;&nbsp;&nbsp;"
                                        +
                                        "TD : " + rs2.getString("pemeriksaan_td") + " mmHg&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "Nadi : " + rs2.getString("pemeriksaan_nadi")
                                        + " x/menit&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "RR : " + rs2.getString("pemeriksaan_rr") + " x/menit&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "Suhu : " + rs2.getString("pemeriksaan_suhu") + " °C&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "SpO2 : " + rs2.getString("pemeriksaan_spo2") + " %&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "BB : " + rs2.getString("pemeriksaan_bb") + " Kg&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "TB : " + rs2.getString("pemeriksaan_tb") + " cm&nbsp;&nbsp;&nbsp;&nbsp;" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%'>Sistem Susunan Saraf Pusat : " +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='35%' border='0'>" +
                                        "Kepala : " + rs2.getString("pemeriksaan_susunan_kepala")
                                        + (rs2.getString("pemeriksaan_susunan_kepala_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("pemeriksaan_susunan_kepala_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='35%' border='0'>" +
                                        "Wajah : " + rs2.getString("pemeriksaan_susunan_wajah")
                                        + (rs2.getString("pemeriksaan_susunan_wajah_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("pemeriksaan_susunan_wajah_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='30%' border='0'>" +
                                        "Leher : " + rs2.getString("pemeriksaan_susunan_leher") +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='35%' border='0'>" +
                                        "Kejang : " + rs2.getString("pemeriksaan_susunan_kejang")
                                        + (rs2.getString("pemeriksaan_susunan_kejang_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("pemeriksaan_susunan_kejang_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='65%' border='0' colspan='2'>" +
                                        "Leher : " + rs2.getString("pemeriksaan_susunan_sensorik") +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%'>Kardiovaskuler : " +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='30%' border='0'>" +
                                        "Pulsasi : " + rs2.getString("pemeriksaan_kardiovaskuler_pulsasi") +
                                        "</td>" +
                                        "<td width='40%' border='0'>" +
                                        "Sirkulasi : " + rs2.getString("pemeriksaan_kardiovaskuler_sirkulasi")
                                        + (rs2.getString("pemeriksaan_kardiovaskuler_sirkulasi_keterangan").equals("")
                                                ? ""
                                                : ", " + rs2
                                                        .getString("pemeriksaan_kardiovaskuler_sirkulasi_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='30%' border='0'>" +
                                        "Denyut Nadi : " + rs2.getString("pemeriksaan_kardiovaskuler_denyut_nadi") +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%'>Respirasi : " +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='25%' border='0'>" +
                                        "Retraksi : " + rs2.getString("pemeriksaan_respirasi_retraksi") +
                                        "</td>" +
                                        "<td width='25%' border='0'>" +
                                        "Pola Nafas : " + rs2.getString("pemeriksaan_respirasi_pola_nafas") +
                                        "</td>" +
                                        "<td width='25%' border='0'>" +
                                        "Suara Nafas : " + rs2.getString("pemeriksaan_respirasi_suara_nafas") +
                                        "</td>" +
                                        "<td width='25%' border='0'>" +
                                        "Batuk & Sekresi : " + rs2.getString("pemeriksaan_respirasi_batuk") +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='25%' border='0'>" +
                                        "Volume : " + rs2.getString("pemeriksaan_respirasi_volume_pernafasan") +
                                        "</td>" +
                                        "<td width='50%' border='0' colspan='2'>" +
                                        "Jenis Pernafasaan : " + rs2.getString("pemeriksaan_respirasi_jenis_pernafasan")
                                        + (rs2.getString("pemeriksaan_respirasi_jenis_pernafasan_keterangan").equals("")
                                                ? ""
                                                : ", " + rs2
                                                        .getString("pemeriksaan_respirasi_jenis_pernafasan_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='25%' border='0'>" +
                                        "Irama : " + rs2.getString("pemeriksaan_respirasi_irama_nafas") +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%'>Gastrointestinal : " +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='33%' border='0'>" +
                                        "Mulut : " + rs2.getString("pemeriksaan_gastrointestinal_mulut")
                                        + (rs2.getString("pemeriksaan_gastrointestinal_mulut_keterangan").equals("")
                                                ? ""
                                                : ", " + rs2.getString("pemeriksaan_gastrointestinal_mulut_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Lidah : " + rs2.getString("pemeriksaan_gastrointestinal_lidah")
                                        + (rs2.getString("pemeriksaan_gastrointestinal_lidah_keterangan").equals("")
                                                ? ""
                                                : ", " + rs2.getString("pemeriksaan_gastrointestinal_lidah_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Gigi : " + rs2.getString("pemeriksaan_gastrointestinal_gigi")
                                        + (rs2.getString("pemeriksaan_gastrointestinal_gigi_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("pemeriksaan_gastrointestinal_gigi_keterangan"))
                                        +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='33%' border='0'>" +
                                        "Tenggorokan : " + rs2.getString("pemeriksaan_gastrointestinal_tenggorokan")
                                        + (rs2.getString("pemeriksaan_gastrointestinal_tenggorokan_keterangan")
                                                .equals("")
                                                        ? ""
                                                        : ", " + rs2.getString(
                                                                "pemeriksaan_gastrointestinal_tenggorokan_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Abdomen : " + rs2.getString("pemeriksaan_gastrointestinal_abdomen")
                                        + (rs2.getString("pemeriksaan_gastrointestinal_abdomen_keterangan").equals("")
                                                ? ""
                                                : ", " + rs2
                                                        .getString("pemeriksaan_gastrointestinal_abdomen_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Peistatik Usus : "
                                        + rs2.getString("pemeriksaan_gastrointestinal_peistatik_usus") +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%' border='0' colspan='3'>" +
                                        "Anus : " + rs2.getString("pemeriksaan_gastrointestinal_anus") +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%'>Neurologi : " +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='33%' border='0'>" +
                                        "Sensorik : " + rs2.getString("pemeriksaan_neurologi_sensorik") +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Penglihatan : " + rs2.getString("pemeriksaan_neurologi_pengelihatan")
                                        + (rs2.getString("pemeriksaan_neurologi_pengelihatan_keterangan").equals("")
                                                ? ""
                                                : ", " + rs2.getString("pemeriksaan_neurologi_pengelihatan_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Alat Bantu Penglihatan : "
                                        + rs2.getString("pemeriksaan_neurologi_alat_bantu_penglihatan") +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='33%' border='0'>" +
                                        "Motorik : " + rs2.getString("pemeriksaan_neurologi_motorik") +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Bicara : " + rs2.getString("pemeriksaan_neurologi_pendengaran") +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Pendengaran : " + rs2.getString("pemeriksaan_neurologi_bicara")
                                        + (rs2.getString("pemeriksaan_neurologi_bicara_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("pemeriksaan_neurologi_bicara_keterangan"))
                                        +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td border='99%' colspan='3'>" +
                                        "Kekuatan Otot : " + rs2.getString("pemeriksaan_neurologi_kekuatan_otot") +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%'>Integument : " +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='24%' border='0'>" +
                                        "Kulit : " + rs2.getString("pemeriksaan_integument_kulit") +
                                        "</td>" +
                                        "<td width='23%' border='0'>" +
                                        "Warna Kulit : " + rs2.getString("pemeriksaan_integument_warnakulit") +
                                        "</td>" +
                                        "<td width='23%' border='0'>" +
                                        "Turgor : " + rs2.getString("pemeriksaan_integument_turgor") +
                                        "</td>" +
                                        "<td width='30%' border='0'>" +
                                        "Resiko Decubitus : " + rs2.getString("pemeriksaan_integument_dekubitas") +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%'>Muskuloskletal : " +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='40%' border='0'>" +
                                        "Oedema : " + rs2.getString("pemeriksaan_muskuloskletal_oedema")
                                        + (rs2.getString("pemeriksaan_muskuloskletal_oedema_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("pemeriksaan_muskuloskletal_oedema_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='30%' border='0'>" +
                                        "Pergerakan Sendi : "
                                        + rs2.getString("pemeriksaan_muskuloskletal_pergerakan_sendi") +
                                        "</td>" +
                                        "<td width='30%' border='0'>" +
                                        "Kekuatan Otot : " + rs2.getString("pemeriksaan_muskuloskletal_kekauatan_otot")
                                        +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='40%' border='0'>" +
                                        "Fraktur : " + rs2.getString("pemeriksaan_muskuloskletal_fraktur")
                                        + (rs2.getString("pemeriksaan_muskuloskletal_fraktur_keterangan").equals("")
                                                ? ""
                                                : ", " + rs2.getString("pemeriksaan_muskuloskletal_fraktur_keterangan"))
                                        +
                                        "</td>" +
                                        "<td width='60%' border='0' colspan='2'>" +
                                        "Nyeri Sendi : " + rs2.getString("pemeriksaan_muskuloskletal_nyeri_sendi")
                                        + (rs2.getString("pemeriksaan_muskuloskletal_nyeri_sendi_keterangan").equals("")
                                                ? ""
                                                : ", " + rs2
                                                        .getString("pemeriksaan_muskuloskletal_nyeri_sendi_keterangan"))
                                        +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%'>Eliminasi : " +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='33%' border='0'>" +
                                        "BAB : Frekuensi : "
                                        + rs2.getString("pemeriksaan_eliminasi_bab_frekuensi_jumlah") + " X/ "
                                        + rs2.getString("pemeriksaan_eliminasi_bab_frekuensi_durasi") +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Konsistensi : " + rs2.getString("pemeriksaan_eliminasi_bab_konsistensi") +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Warna : " + rs2.getString("pemeriksaan_eliminasi_bab_warna") +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='33%' border='0'>" +
                                        "BAK : Frekuensi : "
                                        + rs2.getString("pemeriksaan_eliminasi_bak_frekuensi_jumlah") + " X/ "
                                        + rs2.getString("pemeriksaan_eliminasi_bak_frekuensi_durasi") +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Warna : " + rs2.getString("pemeriksaan_eliminasi_bak_warna") +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Lain-lain : " + rs2.getString("pemeriksaan_eliminasi_bak_lainlain") +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "III. POLA KEHIDUPAN SEHARI - HARI " +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='100%'>a. Pola Aktifitas :" +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='33%' border='0'>" +
                                        "Mandi : " + rs2.getString("pola_aktifitas_mandi") +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Makan/Minum : " + rs2.getString("pola_aktifitas_makanminum") +
                                        "</td>" +
                                        "<td width='33%' border='0'>" +
                                        "Berpakaian : " + rs2.getString("pola_aktifitas_berpakaian") +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='33%' border='0'>" +
                                        "Eliminasi : " + rs2.getString("pola_aktifitas_eliminasi") +
                                        "</td>" +
                                        "<td width='66%' border='0' colspan='2'>" +
                                        "Berpindah : " + rs2.getString("pola_aktifitas_berpindah") +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%'>b. Pola Nutrisi :" +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='30%' border='0'>" +
                                        "Porsi Makan : " + rs2.getString("pola_nutrisi_porsi_makan") + " porsi" +
                                        "</td>" +
                                        "<td width='30%' border='0'>" +
                                        "Frekuensi Makan : " + rs2.getString("pola_nutrisi_frekuesi_makan") + "x/hari" +
                                        "</td>" +
                                        "<td width='40%' border='0'>" +
                                        "Jenis Makanan : " + rs2.getString("pola_nutrisi_jenis_makanan") +
                                        "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%'>c. Pola Tidur : Lama Tidur "
                                        + rs2.getString("pola_tidur_lama_tidur") + " jam/hari, "
                                        + rs2.getString("pola_tidur_gangguan") + "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "IV. PENGKAJIAN FUNGSI" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='33%' border='0'>a. Kemampuan Aktifitas Sehari-hari : "
                                        + rs2.getString("pengkajian_fungsi_kemampuan_sehari") + "</td>" +
                                        "<td width='33%' border='0'>b. Berjalan : "
                                        + rs2.getString("pengkajian_fungsi_berjalan")
                                        + (rs2.getString("pengkajian_fungsi_berjalan_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("pengkajian_fungsi_berjalan_keterangan"))
                                        + "</td>" +
                                        "<td width='33%' border='0'>c. Aktifitas : "
                                        + rs2.getString("pengkajian_fungsi_aktifitas") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='33%' border='0'>d. Alat Ambulasi : "
                                        + rs2.getString("pengkajian_fungsi_ambulasi") + "</td>" +
                                        "<td width='33%' border='0'>e. Ekstremitas Atas : "
                                        + rs2.getString("pengkajian_fungsi_ekstrimitas_atas")
                                        + (rs2.getString("pengkajian_fungsi_ekstrimitas_atas_keterangan").equals("")
                                                ? ""
                                                : ", " + rs2.getString("pengkajian_fungsi_ekstrimitas_atas_keterangan"))
                                        + "</td>" +
                                        "<td width='33%' border='0'>f. Ekstremitas Bawah : "
                                        + rs2.getString("pengkajian_fungsi_ekstrimitas_bawah")
                                        + (rs2.getString("pengkajian_fungsi_ekstrimitas_bawah_keterangan").equals("")
                                                ? ""
                                                : ", " + rs2
                                                        .getString("pengkajian_fungsi_ekstrimitas_bawah_keterangan"))
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='33%' border='0'>g. Kemampuan Menggenggam : "
                                        + rs2.getString("pengkajian_fungsi_menggenggam")
                                        + (rs2.getString("pengkajian_fungsi_menggenggam_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("pengkajian_fungsi_menggenggam_keterangan"))
                                        + "</td>" +
                                        "<td width='33%' border='0'>h. Kemampuan Koordinasi : "
                                        + rs2.getString("pengkajian_fungsi_koordinasi")
                                        + (rs2.getString("pengkajian_fungsi_koordinasi_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("pengkajian_fungsi_koordinasi_keterangan"))
                                        + "</td>" +
                                        "<td width='33%' border='0'>i. Kesimpulan Gangguan Fungsi : "
                                        + rs2.getString("pengkajian_fungsi_kesimpulan") + "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +

                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "V. RIWAYAT PSIKOLOGIS – SOSIAL – EKONOMI – BUDAYA – SPIRITUAL" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='49%' border='0'>a. Kondisi Psikologis</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + rs2.getString("riwayat_psiko_kondisi_psiko")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>b. Adakah Perilaku</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + rs2.getString("riwayat_psiko_perilaku")
                                        + (rs2.getString("riwayat_psiko_perilaku_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("riwayat_psiko_perilaku_keterangan"))
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>c. Gangguan Jiwa di Masa Lalu</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + rs2.getString("riwayat_psiko_gangguan_jiwa")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>d. Hubungan Pasien dengan Anggota Keluarga</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + rs2.getString("riwayat_psiko_hubungan_keluarga")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>e. Agama</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + Agama.getText() + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>f. Tinggal Dengan</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + rs2.getString("riwayat_psiko_tinggal")
                                        + (rs2.getString("riwayat_psiko_tinggal_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("riwayat_psiko_tinggal_keterangan"))
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>g. Pekerjaan</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + Pekerjaan.getText() + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>h. Pembayaran</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + rs.getString("png_jawab") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>i. Nilai-nilai Kepercayaan/Budaya Yang Perlu Diperhatikan</td>"
                                        +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + rs2.getString("riwayat_psiko_nilai_kepercayaan")
                                        + (rs2.getString("riwayat_psiko_nilai_kepercayaan_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("riwayat_psiko_nilai_kepercayaan_keterangan"))
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>j. Bahasa Sehari-hari</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + Bahasa.getText() + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>k. Pendidikan Pasien</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + Pendidikan.getText() + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>l. Pendidikan P.J.</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + rs2.getString("riwayat_psiko_pendidikan_pj")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='49%' border='0'>m. Edukasi Diberikan Kepada</td>" +
                                        "<td width='1%' border='0'>:</td>" +
                                        "<td width='50%' border='0'>" + rs2.getString("riwayat_psiko_edukasi_diberikan")
                                        + (rs2.getString("riwayat_psiko_edukasi_diberikan_keterangan").equals("") ? ""
                                                : ", " + rs2.getString("riwayat_psiko_edukasi_diberikan_keterangan"))
                                        + "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "VI. RIWAYAT IMUNISASI" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='70%' bgcolor='#FFFAF8' align='center' valign='middle'>Imunisasi</td>"
                                        +
                                        "<td width='5%' bgcolor='#FFFAF8' align='center' valign='middle'>1</td>" +
                                        "<td width='5%' bgcolor='#FFFAF8' align='center' valign='middle'>2</td>" +
                                        "<td width='5%' bgcolor='#FFFAF8' align='center' valign='middle'>3</td>" +
                                        "<td width='5%' bgcolor='#FFFAF8' align='center' valign='middle'>4</td>" +
                                        "<td width='5%' bgcolor='#FFFAF8' align='center' valign='middle'>5</td>" +
                                        "<td width='5%' bgcolor='#FFFAF8' align='center' valign='middle'>6</td>" +
                                        "</tr>");
                        try {
                            rs3 = koneksi.prepareStatement(
                                    "select master_imunisasi.kode_imunisasi,master_imunisasi.nama_imunisasi from master_imunisasi inner join riwayat_imunisasi on riwayat_imunisasi.kode_imunisasi=master_imunisasi.kode_imunisasi "
                                            +
                                            "where riwayat_imunisasi.no_rkm_medis='" + NoRM.getText().trim()
                                            + "' group by master_imunisasi.kode_imunisasi order by master_imunisasi.kode_imunisasi")
                                    .executeQuery();
                            while (rs3.next()) {
                                ke1 = "";
                                ke2 = "";
                                ke3 = "";
                                ke4 = "";
                                ke5 = "";
                                ke6 = "";
                                try {
                                    rs4 = koneksi
                                            .prepareStatement("select * from riwayat_imunisasi where no_rkm_medis='"
                                                    + NoRM.getText().trim() + "'and kode_imunisasi='"
                                                    + rs3.getString("kode_imunisasi") + "'")
                                            .executeQuery();
                                    while (rs4.next()) {
                                        if (rs4.getInt("no_imunisasi") == 1) {
                                            ke1 = "&#10003;";
                                        }
                                        if (rs4.getInt("no_imunisasi") == 2) {
                                            ke2 = "&#10003;";
                                        }
                                        if (rs4.getInt("no_imunisasi") == 3) {
                                            ke3 = "&#10003;";
                                        }
                                        if (rs4.getInt("no_imunisasi") == 4) {
                                            ke4 = "&#10003;";
                                        }
                                        if (rs4.getInt("no_imunisasi") == 5) {
                                            ke5 = "&#10003;";
                                        }
                                        if (rs4.getInt("no_imunisasi") == 6) {
                                            ke6 = "&#10003;";
                                        }
                                    }
                                } catch (Exception e) {
                                    System.out.println("Notif : " + e);
                                } finally {
                                    if (rs4 != null) {
                                        rs4.close();
                                    }
                                }
                                htmlContent.append("<tr>" +
                                        "<td align='left'>" + rs3.getString("nama_imunisasi") + "</td>" +
                                        "<td align='center'>" + ke1 + "</td>" +
                                        "<td align='center'>" + ke2 + "</td>" +
                                        "<td align='center'>" + ke3 + "</td>" +
                                        "<td align='center'>" + ke4 + "</td>" +
                                        "<td align='center'>" + ke5 + "</td>" +
                                        "<td align='center'>" + ke6 + "</td>" +
                                        "</tr>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : " + e);
                        } finally {
                            if (rs3 != null) {
                                rs3.close();
                            }
                        }

                        htmlContent.append(
                                "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "VII. RIWAYAT TUMBUH KEMBANG ANAK" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='33%' border='0'>a. Tengkurap, usia "
                                        + rs2.getString("usiatengkurap") + "</td>" +
                                        "<td width='33%' border='0'>b. Duduk, usia " + rs2.getString("usiaduduk")
                                        + "</td>" +
                                        "<td width='33%' border='0'>c. Berdiri, usia " + rs2.getString("usiaberdiri")
                                        + "</td>" +
                                        "<td width='33%' border='0'>d. Pertumbuhan gigi pertama, usia "
                                        + rs2.getString("usiagigipertama") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='33%' border='0'>e. Berjalan, usia " + rs2.getString("usiaberjalan")
                                        + "</td>" +
                                        "<td width='33%' border='0'>f. Bicara, usia " + rs2.getString("usiabicara")
                                        + "</td>" +
                                        "<td width='33%' border='0'>g. Senyum, usia " + rs2.getString("usiasenyum")
                                        + "</td>" +
                                        "<td width='33%' border='0'>h. Miring, usia " + rs2.getString("usiamiring")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%' border='0' colspan='4'>Gangguan perkembangan mental / emosi, bila ada, jelaskan "
                                        + rs2.getString("gangguanemosi") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%' border='0' colspan='4'>Riwayat Sekolah :  "
                                        + rs2.getString("riwayatsekolah") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%' border='0' colspan='4'>RIWAYAT MAKAN - MINUM (Berapa Lama, Berapa Kali dan Jumlah Pemberian)</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%' border='0' colspan='4'>ASI :  " + rs2.getString("asi")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%' border='0' colspan='4'>Alasan ASI dihentikan :  "
                                        + rs2.getString("alasan_berhenti_asi") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%' border='0' colspan='4'>Susu Sapi / buatan :  "
                                        + rs2.getString("susu") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%' border='0' colspan='4'>Buah / Sayuran :  "
                                        + rs2.getString("buah") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='100%' border='0' colspan='4'>Makanan Padat dan Lauk :  "
                                        + rs2.getString("makan_padat") + "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "VIII. PENILAIAN TINGKAT NYERI" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='50%' border='0'>Tingkat Nyeri : " + rs2.getString("penilaian_nyeri")
                                        + ", Waktu / Durasi : " + rs2.getString("penilaian_nyeri_waktu") + " Menit</td>"
                                        +
                                        "<td width='50%' border='0'>Penyebab : "
                                        + rs2.getString("penilaian_nyeri_penyebab")
                                        + (rs2.getString("penilaian_nyeri_ket_penyebab").equals("") ? ""
                                                : ", " + rs2.getString("penilaian_nyeri_ket_penyebab"))
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='50%' border='0'>Kualitas : "
                                        + rs2.getString("penilaian_nyeri_kualitas")
                                        + (rs2.getString("penilaian_nyeri_ket_kualitas").equals("") ? ""
                                                : ", " + rs2.getString("penilaian_nyeri_ket_kualitas"))
                                        + "</td>" +
                                        "<td width='50%' border='0'>Severity : Skala Nyeri "
                                        + rs2.getString("penilaian_nyeri_skala") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td colspan='0' border='0'>Wilayah :</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='50%' border='0'>&nbsp;&nbsp;&nbsp;&nbsp;Lokasi : "
                                        + rs2.getString("penilaian_nyeri_lokasi") + "</td>" +
                                        "<td width='50%' border='0'>Menyebar : "
                                        + rs2.getString("penilaian_nyeri_menyebar") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td width='50%' border='0'>Nyeri hilang bila : "
                                        + rs2.getString("penilaian_nyeri_hilang")
                                        + (rs2.getString("penilaian_nyeri_ket_hilang").equals("") ? ""
                                                : ", " + rs2.getString("penilaian_nyeri_ket_hilang"))
                                        + "</td>" +
                                        "<td width='50%' border='0'>Diberitahukan pada dokter ? "
                                        + rs2.getString("penilaian_nyeri_diberitahukan_dokter")
                                        + (rs2.getString("penilaian_nyeri_jam_diberitahukan_dokter").equals("") ? ""
                                                : ", Jam : "
                                                        + rs2.getString("penilaian_nyeri_jam_diberitahukan_dokter"))
                                        + "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "IX. PENILAIAN RESIKO JATUH" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td width='100%' border='0'>Skala Humpty Dumpty :" +
                                        "<table width='99%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr class='isi'>" +
                                        "<td width='50%' bgcolor='#FFFAF8' align='center'>Parameter</td>" +
                                        "<td width='40%' bgcolor='#FFFAF8' align='center'>Kriteria</td>" +
                                        "<td width='10%' bgcolor='#FFFAF8' align='center'>Skor</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td>1. Umur</td>" +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_skala1") + "</td>"
                                        +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_nilai2") + "</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td>2. Jenis Kelamin</td>" +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_skala2") + "</td>"
                                        +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_nilai2") + "</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td>3. Diagnosa</td>" +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_skala3") + "</td>"
                                        +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_nilai3") + "</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td>4. Gangguan Kognitif</td>" +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_skala4") + "</td>"
                                        +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_nilai4") + "</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td>5. Faktor Lingkungan</td>" +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_skala5") + "</td>"
                                        +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_nilai5") + "</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td>6. Efek Obat Penenang / Operasi / Anastesi</td>" +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_skala6") + "</td>"
                                        +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_nilai6") + "</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td>7. Penggunaan Obat</td>" +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_skala7") + "</td>"
                                        +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_nilai7") + "</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td align='right' colspan='2'>Total :</td>" +
                                        "<td align='center'>" + rs2.getString("penilaian_humptydumpty_totalnilai")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td align='right'>Hasil Skrining :</td>" +
                                        "<td align='center' colspan='2'>" + rs2.getString("hasil_skrining") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td align='right'>Saran :</td>" +
                                        "<td align='center' colspan='2'>" + rs2.getString("saran") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td align='center' colspan='3'>");

                        if (rs2.getInt("penilaian_humptydumpty_totalnilai") < 12) {
                            htmlContent.append(
                                    "Tingkat Resiko : Risiko Rendah (7-11), Tindakan : Intervensi pencegahan risiko jatuh standar");
                        } else if (rs2.getInt("penilaian_humptydumpty_totalnilai") < 7) {
                            htmlContent.append(
                                    "Tingkat Resiko : Risiko Rendah (0-7), Tindakan : Intervensi pencegahan risiko jatuh standar");
                        } else if (rs2.getInt("penilaian_humptydumpty_totalnilai") > 12) {
                            htmlContent.append(
                                    "Tingkat Resiko : Risiko Tinggi (>=12), Tindakan : Intervensi risiko jatuh tinggi(pasang gelang warna kuning)");
                        } else if (rs2.getInt("penilaian_humptydumpty_totalnilai") == 12) {
                            htmlContent.append(
                                    "Tingkat Resiko : Risiko Tinggi (>=12), Tindakan : Intervensi risiko jatuh tinggi(pasang gelang warna kuning)");
                        }

                        htmlContent.append(
                                "</td>" +
                                        "</tr>" +

                                        "</table>" +
                                        "</td>" +
                                        "</tr>");
                        htmlContent.append(
                                "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "X. SKRINING GIZI" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td valign='middle' bgcolor='#FFFAF8' align='center' width='5%'>No</td>" +
                                        "<td valign='middle' bgcolor='#FFFAF8' align='center' width='55%'>Parameter</td>"
                                        +
                                        "<td valign='middle' bgcolor='#FFFAF8' align='center' width='40%' colspan='2'>Nilai</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>1</td>" +
                                        "<td valign='top'>Apakah ada penurunan BB yang tidak diinginkan selama 6 bulan terakhir ?</td>"
                                        +
                                        "<td valign='top' align='center' width='35%'>" + rs2.getString("skrining_gizi1")
                                        + "</td>" +
                                        "<td valign='top' align='right' width='5%'>" + rs2.getString("nilai_gizi1")
                                        + "&nbsp;&nbsp;</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>2</td>" +
                                        "<td valign='top'>Apakah asupan makan berkurang karena tidak nafsu makan ?</td>"
                                        +
                                        "<td valign='top' align='center' width='35%'>" + rs2.getString("skrining_gizi2")
                                        + "</td>" +
                                        "<td valign='top' align='right' width='5%'>" + rs2.getString("nilai_gizi2")
                                        + "&nbsp;&nbsp;</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' align='left' colspan='2'>Total Skor : </td>" +
                                        "<td valign='top' align='right' colspan='2'>"
                                        + rs2.getString("nilai_total_gizi") + "&nbsp;&nbsp;</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' align='left' colspan='4' border='0'>Pasien dengan diagnosis khusus : "
                                        + rs2.getString("skrining_gizi_diagnosa_khusus")
                                        + (rs2.getString("skrining_gizi_ket_diagnosa_khusus").equals("") ? ""
                                                : ", " + rs2.getString("skrining_gizi_ket_diagnosa_khusus"))
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' align='left' colspan='4' border='0'>Sudah dibaca dan diketahui oleh Dietisen : "
                                        + rs2.getString("skrining_gizi_diketahui_dietisen")
                                        + (rs2.getString("skrining_gizi_jam_diketahui_dietisen").equals("") ? ""
                                                : ", " + rs2.getString("skrining_gizi_jam_diketahui_dietisen"))
                                        + "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0px' class='tbl_form'>"
                                        +
                                        "<tr>" +
                                        "<td valign='middle' bgcolor='#FFFAF8' align='center' width='50%'>MASALAH KEPERAWATAN :</td>"
                                        +
                                        "<td valign='middle' bgcolor='#FFFAF8' align='center' width='50%'>RENCANA KEPERAWATAN :</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top'>");
                        try {
                            rs3 = koneksi.prepareStatement(
                                    "select master_masalah_keperawatan.nama_masalah from master_masalah_keperawatan " +
                                            "inner join penilaian_awal_keperawatan_ranap_masalah_anak_customrsms on penilaian_awal_keperawatan_ranap_masalah_anak_customrsms.kode_masalah=master_masalah_keperawatan.kode_masalah "
                                            +
                                            "where penilaian_awal_keperawatan_ranap_masalah_anak_customrsms.no_rawat='"
                                            + norawat
                                            + "' order by penilaian_awal_keperawatan_ranap_masalah_anak_customrsms.kode_masalah")
                                    .executeQuery();
                            while (rs3.next()) {
                                htmlContent.append(rs3.getString("nama_masalah") + "<br>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : " + e);
                        } finally {
                            if (rs3 != null) {
                                rs3.close();
                            }
                        }
                        htmlContent.append("</td>" +
                                "<td valign='top'>");
                        try {
                            rs3 = koneksi.prepareStatement(
                                    "select master_rencana_keperawatan.rencana_keperawatan from master_rencana_keperawatan "
                                            +
                                            "inner join penilaian_awal_keperawatan_ranap_rencana_anak_customrsms on penilaian_awal_keperawatan_ranap_rencana_anak_customrsms.kode_rencana=master_rencana_keperawatan.kode_rencana "
                                            +
                                            "where penilaian_awal_keperawatan_ranap_rencana_anak_customrsms.no_rawat='"
                                            + norawat
                                            + "' order by penilaian_awal_keperawatan_ranap_rencana_anak_customrsms.kode_rencana")
                                    .executeQuery();
                            while (rs3.next()) {
                                htmlContent.append(rs3.getString("rencana_keperawatan") + "<br>");
                            }
                        } catch (Exception e) {
                            System.out.println("Notif : " + e);
                        } finally {
                            if (rs3 != null) {
                                rs3.close();
                            }
                        }
                        htmlContent.append(rs2.getString("rencana") +
                                "</td>" +
                                "</tr>" +
                                "</table>" +
                                "</td>" +
                                "</tr>");
                    }
                    htmlContent.append(
                            "</table>" +
                                    "</td>" +
                                    "</tr>");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : " + e);
            } finally {
                if (rs2 != null) {
                    rs2.close();
                }
            }
        }
    } catch (Exception e) {
        System.out.println("Notif Asuhan Rawat Inap Anak: " + e);
    }
}

private void menampilkanResumeMedis(String norawat) {
    try {
        if (chkResume.isSelected() == true) {
            try {
                rs2 = koneksi.prepareStatement(
                        "select resume_pasien.kd_dokter,dokter.nm_dokter,resume_pasien.kondisi_pulang,resume_pasien.keluhan_utama, "
                                +
                                "resume_pasien.jalannya_penyakit,resume_pasien.pemeriksaan_penunjang,resume_pasien.hasil_laborat,resume_pasien.diagnosa_utama,resume_pasien.kd_diagnosa_utama, "
                                +
                                "resume_pasien.diagnosa_sekunder,resume_pasien.kd_diagnosa_sekunder,resume_pasien.diagnosa_sekunder2,resume_pasien.kd_diagnosa_sekunder2, "
                                +
                                "resume_pasien.diagnosa_sekunder3,resume_pasien.kd_diagnosa_sekunder3,resume_pasien.diagnosa_sekunder4,resume_pasien.kd_diagnosa_sekunder4, "
                                +
                                "resume_pasien.prosedur_utama,resume_pasien.kd_prosedur_utama,resume_pasien.prosedur_sekunder,resume_pasien.kd_prosedur_sekunder, "
                                +
                                "resume_pasien.prosedur_sekunder2,resume_pasien.kd_prosedur_sekunder2,resume_pasien.prosedur_sekunder3,resume_pasien.kd_prosedur_sekunder3, "
                                +
                                "resume_pasien.obat_pulang from resume_pasien inner join dokter on resume_pasien.kd_dokter=dokter.kd_dokter "
                                +
                                "where resume_pasien.no_rawat='" + norawat + "'")
                        .executeQuery();
                if (rs2.next()) {
                    htmlContent.append(
                            "<tr class='isi'>" +
                                    "<td valign='top' width='2%'></td>" +
                                    "<td valign='top' width='18%'>Resume Medis Rawat Jalan</td>" +
                                    "<td valign='top' width='1%' align='center'>:</td>" +
                                    "<td valign='top' width='79%'>" +
                                    "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"
                                    +
                                    "<tr align='center'>" +
                                    "<td valign='top' width='20%' bgcolor='#FFFAF8'>Status</td>" +
                                    "<td valign='top' width='20%' bgcolor='#FFFAF8'>Kode Dokter</td>" +
                                    "<td valign='top' width='40%' bgcolor='#FFFAF8'>Nama Dokter</td>" +
                                    "<td valign='top' width='20%' bgcolor='#FFFAF8'>Kondisi Pulang</td>" +
                                    "</tr>");
                    rs2.beforeFirst();
                    while (rs2.next()) {
                        htmlContent.append(
                                "<tr>" +
                                        "<td valign='top'>" + rs.getString("status_lanjut") + "</td>" +
                                        "<td valign='top'>" + rs2.getString("kd_dokter") + "</td>" +
                                        "<td valign='top'>" + rs2.getString("nm_dokter") + "</td>" +
                                        "<td valign='top'>" + rs2.getString("kondisi_pulang") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Keluhan utama riwayat penyakit yang positif :<br>"
                                        + rs2.getString("keluhan_utama").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Jalannya penyakit selama perawatan :<br>"
                                        + rs2.getString("jalannya_penyakit").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Pemeriksaan penunjang yang positif :<br>"
                                        + rs2.getString("pemeriksaan_penunjang").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Hasil laboratorium yang positif :<br>"
                                        + rs2.getString("hasil_laborat").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Diagnosa Akhir :<br>" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"
                                        +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Utama</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_utama")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_utama") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 1</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 2</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder2")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder2") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 3</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder3")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder3") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 4</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder4")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder4") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Utama</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_utama")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_utama") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Sekunder 1</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_sekunder")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_sekunder") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Sekunder 2</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_sekunder2")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_sekunder2") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Sekunder 3</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_sekunder3")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_sekunder3") + "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Obat-obatan waktu pulang/nasihat :<br>"
                                        + rs2.getString("obat_pulang").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>"
                                        +
                                        "</tr>");
                        w++;
                    }
                    htmlContent.append(
                            "</table>" +
                                    "</td>" +
                                    "</tr>");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : " + e);
            } finally {
                if (rs2 != null) {
                    rs2.close();
                }
            }
            // end resume rawat jalan

            // resume rawat jalan custom
            try {
                rs2 = koneksi.prepareStatement(
                        "select resume_pasien_ralan_customrsms.kd_dokter,dokter.nm_dokter,resume_pasien_ralan_customrsms.kondisi_pulang,resume_pasien_ralan_customrsms.keluhan_utama, "
                                +
                                "resume_pasien_ralan_customrsms.jalannya_penyakit,resume_pasien_ralan_customrsms.pemeriksaan_penunjang,resume_pasien_ralan_customrsms.hasil_laborat,resume_pasien_ralan_customrsms.diagnosa_utama,resume_pasien_ralan_customrsms.kd_diagnosa_utama, "
                                +
                                "resume_pasien_ralan_customrsms.diagnosa_sekunder,resume_pasien_ralan_customrsms.kd_diagnosa_sekunder,resume_pasien_ralan_customrsms.diagnosa_sekunder2,resume_pasien_ralan_customrsms.kd_diagnosa_sekunder2, "
                                +
                                "resume_pasien_ralan_customrsms.diagnosa_sekunder3,resume_pasien_ralan_customrsms.kd_diagnosa_sekunder3,resume_pasien_ralan_customrsms.diagnosa_sekunder4,resume_pasien_ralan_customrsms.kd_diagnosa_sekunder4, "
                                +
                                "resume_pasien_ralan_customrsms.prosedur_utama,resume_pasien_ralan_customrsms.kd_prosedur_utama,resume_pasien_ralan_customrsms.prosedur_sekunder,resume_pasien_ralan_customrsms.kd_prosedur_sekunder, "
                                +
                                "resume_pasien_ralan_customrsms.prosedur_sekunder2,resume_pasien_ralan_customrsms.kd_prosedur_sekunder2,resume_pasien_ralan_customrsms.prosedur_sekunder3,resume_pasien_ralan_customrsms.kd_prosedur_sekunder3, "
                                +
                                "resume_pasien_ralan_customrsms.obat_pulang,resume_pasien_ralan_customrsms.pemeriksaan_fisik,resume_pasien_ralan_customrsms.obat_di_rs from resume_pasien_ralan_customrsms inner join dokter on resume_pasien_ralan_customrsms.kd_dokter=dokter.kd_dokter "
                                +
                                "where resume_pasien_ralan_customrsms.no_rawat='" + norawat + "'")
                        .executeQuery();
                if (rs2.next()) {
                    htmlContent.append(
                            "<tr class='isi'>" +
                                    "<td valign='top' width='2%'></td>" +
                                    "<td valign='top' width='18%'>Resume Medis Rawat Jalan PKU</td>" +
                                    "<td valign='top' width='1%' align='center'>:</td>" +
                                    "<td valign='top' width='79%'>" +
                                    "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"
                                    +
                                    "<tr align='center'>" +
                                    "<td valign='top' width='20%' bgcolor='#FFFAF8'>Status</td>" +
                                    "<td valign='top' width='20%' bgcolor='#FFFAF8'>Kode Dokter</td>" +
                                    "<td valign='top' width='40%' bgcolor='#FFFAF8'>Nama Dokter</td>" +
                                    "<td valign='top' width='20%' bgcolor='#FFFAF8'>Kondisi Pulang</td>" +
                                    "</tr>");
                    rs2.beforeFirst();
                    while (rs2.next()) {
                        htmlContent.append(
                                "<tr>" +
                                        "<td valign='top'>" + rs.getString("status_lanjut") + "</td>" +
                                        "<td valign='top'>" + rs2.getString("kd_dokter") + "</td>" +
                                        "<td valign='top'>" + rs2.getString("nm_dokter") + "</td>" +
                                        "<td valign='top'>" + rs2.getString("kondisi_pulang") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Keluhan utama riwayat penyakit yang positif :<br>"
                                        + rs2.getString("keluhan_utama").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Jalannya penyakit selama perawatan :<br>"
                                        + rs2.getString("jalannya_penyakit").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Pemeriksaan penunjang yang positif :<br>"
                                        + rs2.getString("pemeriksaan_penunjang").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Hasil laboratorium yang positif :<br>"
                                        + rs2.getString("hasil_laborat").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Pemeriksaan Fisik :<br>"
                                        + rs2.getString("pemeriksaan_fisik").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Pemberian Obat :<br>"
                                        + rs2.getString("obat_di_rs").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Diagnosa Akhir :<br>" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"
                                        +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Utama</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_utama")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_utama") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 1</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 2</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder2")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder2") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 3</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder3")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder3") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 4</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder4")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder4") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Utama</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_utama")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_utama") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Sekunder 1</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_sekunder")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_sekunder") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Sekunder 2</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_sekunder2")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_sekunder2") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Sekunder 3</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_sekunder3")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_sekunder3") + "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='4'>Obat-obatan waktu pulang/nasihat :<br>"
                                        + rs2.getString("obat_pulang").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>"
                                        +
                                        "</tr>");
                        w++;
                    }
                    htmlContent.append(
                            "</table>" +
                                    "</td>" +
                                    "</tr>");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : " + e);
            } finally {
                if (rs2 != null) {
                    rs2.close();
                }
            }
            // end resume rawat jalan custom

            // resume rawat inap custom
            try {
                rs2 = koneksi.prepareStatement(
                        "select reg_periksa.no_rawat,reg_periksa.no_rkm_medis,pasien.nm_pasien,resume_pasien_ranap_customrsms.kd_dokter,dokter.nm_dokter,reg_periksa.kd_dokter as kodepengirim,pengirim.nm_dokter as pengirim,reg_periksa.tgl_registrasi,reg_periksa.jam_reg,resume_pasien_ranap_customrsms.diagnosa_awal,resume_pasien_ranap_customrsms.alasan,"
                                +
                                "resume_pasien_ranap_customrsms.rawat_tim_dokter,resume_pasien_ranap_customrsms.keluhan_utama,resume_pasien_ranap_customrsms.lama_penyakit,"
                                +
                                "resume_pasien_ranap_customrsms.keluhan_lain,resume_pasien_ranap_customrsms.penyakit_keluarga,resume_pasien_ranap_customrsms.pemeriksaan_fisik,"
                                +
                                "resume_pasien_ranap_customrsms.pemeriksaan_penunjang,resume_pasien_ranap_customrsms.hasil_laborat,resume_pasien_ranap_customrsms.tindakan_dan_operasi,resume_pasien_ranap_customrsms.obat_di_rs,resume_pasien_ranap_customrsms.diagnosa_utama,resume_pasien_ranap_customrsms.kd_diagnosa_utama,resume_pasien_ranap_customrsms.diagnosa_sekunder,resume_pasien_ranap_customrsms.kd_diagnosa_sekunder,resume_pasien_ranap_customrsms.diagnosa_sekunder2,resume_pasien_ranap_customrsms.kd_diagnosa_sekunder2,resume_pasien_ranap_customrsms.diagnosa_sekunder3,resume_pasien_ranap_customrsms.kd_diagnosa_sekunder3,resume_pasien_ranap_customrsms.diagnosa_sekunder4,resume_pasien_ranap_customrsms.kd_diagnosa_sekunder4,resume_pasien_ranap_customrsms.prosedur_utama,resume_pasien_ranap_customrsms.kd_prosedur_utama,resume_pasien_ranap_customrsms.prosedur_sekunder,resume_pasien_ranap_customrsms.kd_prosedur_sekunder,resume_pasien_ranap_customrsms.prosedur_sekunder2,resume_pasien_ranap_customrsms.kd_prosedur_sekunder2,resume_pasien_ranap_customrsms.prosedur_sekunder3,resume_pasien_ranap_customrsms.kd_prosedur_sekunder3,resume_pasien_ranap_customrsms.penyebab_kematian,resume_pasien_ranap_customrsms.latihan,resume_pasien_ranap_customrsms.diet,resume_pasien_ranap_customrsms.lab_belum,resume_pasien_ranap_customrsms.edukasi,resume_pasien_ranap_customrsms.kondisi_gawat,resume_pasien_ranap_customrsms.kondisi_pulang,"
                                +
                                "resume_pasien_ranap_customrsms.ket_kondisi,resume_pasien_ranap_customrsms.obat_pulang,reg_periksa.kd_pj,penjab.png_jawab,"
                                +
                                "reg_periksa.umurdaftar,reg_periksa.sttsumur,pasien.pekerjaan,pasien.jk,pasien.tgl_lahir,concat(pasien.alamat,', ',kelurahan.nm_kel,', ',kecamatan.nm_kec,', ',kabupaten.nm_kab) as alamat from resume_pasien_ranap_customrsms inner join reg_periksa on resume_pasien_ranap_customrsms.no_rawat=reg_periksa.no_rawat "
                                +
                                "inner join pasien on reg_periksa.no_rkm_medis=pasien.no_rkm_medis " +
                                "inner join dokter on resume_pasien_ranap_customrsms.kd_dokter=dokter.kd_dokter " +
                                "inner join dokter as pengirim on reg_periksa.kd_dokter=pengirim.kd_dokter " +
                                "inner join penjab on penjab.kd_pj=reg_periksa.kd_pj " +
                                "inner join kelurahan on pasien.kd_kel=kelurahan.kd_kel " +
                                "inner join kecamatan on pasien.kd_kec=kecamatan.kd_kec " +
                                "inner join kabupaten on pasien.kd_kab=kabupaten.kd_kab where reg_periksa.no_rawat='"
                                + norawat + "'")
                        .executeQuery();
                if (rs2.next()) {
                    htmlContent.append(
                            "<tr class='isi'>" +
                                    "<td valign='top' width='2%'></td>" +
                                    "<td valign='top' width='18%'>Resume Medis Rawat Inap PKU</td>" +
                                    "<td valign='top' width='1%' align='center'>:</td>" +
                                    "<td valign='top' width='79%'>" +
                                    "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"
                                    +
                                    "<tr align='center'>" +
                                    "<td valign='top' width='20%' bgcolor='#FFFAF8'>Status</td>" +
                                    "<td valign='top' width='20%' bgcolor='#FFFAF8'>Kode Dokter</td>" +
                                    "<td valign='top' width='40%' bgcolor='#FFFAF8'>Nama Dokter</td>" +
                                    "<td valign='top' width='20%' bgcolor='#FFFAF8'>Kondisi Pulang</td>" +
                                    "</tr>");
                    rs2.beforeFirst();
                    while (rs2.next()) {
                        htmlContent.append(
                                "<tr>" +
                                        "<td valign='top' align='center'>" + rs.getString("status_lanjut") + "</td>" +
                                        "<td valign='top' align='center'>" + rs2.getString("kd_dokter") + "</td>" +
                                        "<td valign='top'>" + rs2.getString("nm_dokter") + "</td>" +
                                        "<td valign='top' align='center'>" + rs2.getString("kondisi_pulang")
                                        + (rs2.getString("ket_kondisi").equals("") ? ""
                                                : ", " + rs2.getString("ket_kondisi"))
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Diagnosa Awal Masuk :<br>"
                                        + rs2.getString("diagnosa_awal").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Alasan Masuk Dirawat :<br>"
                                        + rs2.getString("alasan").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Keluhan Utama :<br>"
                                        + rs2.getString("keluhan_utama").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Lama Penyakit :<br>"
                                        + rs2.getString("lama_penyakit").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Keluhan Lain :<br>"
                                        + rs2.getString("keluhan_lain").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Penyakit Keluarga :<br>"
                                        + rs2.getString("penyakit_keluarga").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Pemeriksaan Fisik :<br>"
                                        + rs2.getString("pemeriksaan_fisik").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Pemeriksaan Penunjang Rad Terpenting :<br>"
                                        + rs2.getString("pemeriksaan_penunjang").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Pemeriksaan Penunjang Lab Terpenting :<br>"
                                        + rs2.getString("hasil_laborat").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Tindakan/Operasi Selama Perawatan :<br>"
                                        + rs2.getString("tindakan_dan_operasi").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Obat-obatan Selama Perawatan :<br>"
                                        + rs2.getString("obat_di_rs").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>"
                                        +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Diagnosa Akhir :<br>" +
                                        "<table width='100%' border='0' align='center' cellpadding='3px' cellspacing='0' class='tbl_form'>"
                                        +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Utama</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_utama")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_utama") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 1</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 2</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder2")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder2") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 3</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder3")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder3") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Diagnosa Sekunder 4</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("diagnosa_sekunder4")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_diagnosa_sekunder4") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Utama</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_utama")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_utama") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Sekunder 1</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_sekunder")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_sekunder") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Sekunder 2</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_sekunder2")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_sekunder2") + "</td>" +
                                        "</tr>" +
                                        "<tr align='left' border='0'>" +
                                        "<td valign='top' width='20%' border='0'>Prosedur Sekunder 3</td><td valign='top' width='60%' border='0'>:&nbsp;"
                                        + rs2.getString("prosedur_sekunder3")
                                        + "</td><td valign='top' width='20%' border='0'>&nbsp;"
                                        + rs2.getString("kd_prosedur_sekunder3") + "</td>" +
                                        "</tr>" +
                                        "</table>" +
                                        "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Penyebab Kematian :<br>"
                                        + rs2.getString("penyebab_kematian").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Latihan :<br>"
                                        + rs2.getString("latihan").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Diet :<br>"
                                        + rs2.getString("diet").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Hasil Lab Yang Belum Selesai (Pending) :<br>"
                                        + rs2.getString("lab_belum").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Instruksi/Anjuran Dan Edukasi (Follow Up) :<br>"
                                        + rs2.getString("edukasi").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Langsung ke IGD bila terjadi :<br>"
                                        + rs2.getString("kondisi_gawat").replaceAll("(\r\n|\r|\n|\n\r)", "<br>")
                                        + "</td>" +
                                        "</tr>" +
                                        "<tr>" +
                                        "<td valign='top' colspan='7'>Obat-obatan Waktu Pulang :<br>"
                                        + rs2.getString("obat_pulang").replaceAll("(\r\n|\r|\n|\n\r)", "<br>") + "</td>"
                                        +
                                        "</tr>");
                        w++;
                    }
                    htmlContent.append(
                            "</table>" +
                                    "</td>" +
                                    "</tr>");
                }
            } catch (Exception e) {
                System.out.println("Notifikasi : " + e);
            } finally {
                if (rs2 != null) {
                    rs2.close();
                }
            }
            // end resume ranap custom
        }
        // end resume medis
    } catch (Exception e) {
        System.out.println("Notif Resume Medis : " + e);
    }
}