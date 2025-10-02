/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package fungsi;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author Owner
 */
public class WarnaTableFarmasi extends DefaultTableCellRenderer {
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column){
        Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        if (row % 2 == 1){
            component.setBackground(new Color(255,244,244));
            component.setForeground(new Color(50,50,50));
        }else{
            component.setBackground(new Color(255,255,255));
            component.setForeground(new Color(50,50,50));
        }  
        
        if(!table.getValueAt(row,12).toString().trim().isEmpty()){
            component.setBackground(new Color(255,243,109));
            component.setForeground(new Color(120,110,50));
        }
        
        if(!table.getValueAt(row,14).toString().trim().isEmpty()){
            component.setBackground(new Color(144, 238, 144)); // Hijau muda (Light Green)
            component.setForeground(new Color(0, 0, 0)); // Hitam (Black)
        }
        
        if (isSelected) {
            component.setForeground(Color.RED);  // Jika diklik, teks menjadi merah
        } else {
            component.setForeground(new Color(50,50,50));
        }
        
        return component;
    }

}
