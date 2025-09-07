package Calendar;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Paint;
import java.awt.Rectangle;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.BevelBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

import Calendar.Calendar.Month;

import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

class MyCellRenderer extends DefaultTableCellRenderer {
	public JComponent getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
		super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
		
		if(value != null && value instanceof String) {
			String str = String.format("%2s", value);
			this.setText(str);
		}
		
		else this.setText("");
		
		this.setFont(new Font("Segoe UI", Font.BOLD, 18));
		this.setForeground(Color.gray);
		this.setHorizontalAlignment(SwingConstants.CENTER);
		this.setOpaque(false);
		
		return this;
	}
}

class MyHeaderRenderer extends JLabel implements TableCellRenderer {

	public MyHeaderRenderer() {
		this.setFont(new Font("Segoe UI", Font.BOLD, 18));
		this.setForeground(Color.gray);
		this.setHorizontalAlignment(SwingConstants.CENTER);
		this.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED));
	}
	
	@Override
	public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,
			int row, int column) {
		// TODO Auto-generated method stub
		this.setText(value.toString());
		return this;
	}
}

class TableBackGroundPaint0 extends JTable {
	TableBackGroundPaint0() {
		super();
		this.setOpaque(false);
		/*DefaultTableCellRenderer myRenderer = new MyCellRenderer();
		myRenderer.setHorizontalAlignment(SwingConstants.CENTER);
		myRenderer.setOpaque(false);*/
		this.setDefaultRenderer(Object.class, new MyCellRenderer());
		this.getTableHeader().setDefaultRenderer(new MyHeaderRenderer());
	}
	
	TableBackGroundPaint0(Object[][] data, Object[] header) {
		super(data, header);
		this.setOpaque(false);
		/*DefaultTableCellRenderer myRenderer = new MyCellRenderer();
		myRenderer.setHorizontalAlignment(SwingConstants.CENTER);
		myRenderer.setOpaque(false);*/
		this.setDefaultRenderer(Object.class, new MyCellRenderer());
		this.getTableHeader().setDefaultRenderer(new MyHeaderRenderer());
	}
	
	@Override
	public void paintComponent(Graphics g) {
		Color backgroundColor = new Color(168, 210, 241);
		Color controlColor = new Color(230, 240, 230);
		int width = this.getWidth();
		int height = this.getHeight();
		Graphics2D g2 = (Graphics2D)g;
		Paint oldPaint = g2.getPaint();
		g2.setPaint(new GradientPaint(0,0, backgroundColor, width, 0, controlColor));
	    g2.fillRect(0, 0, width, height);
	    g2.setPaint(oldPaint);
	    
	    for(int row: this.getSelectedRows()) {
	    	Rectangle start = this.getCellRect(row, 0, true);
	    	Rectangle end = this.getCellRect(row, this.getColumnCount()-1, true);
	    	g2.setPaint(new GradientPaint(start.x, 0, controlColor, (int)((end.x+end.width-start.x)*1.25), 0, Color.green));
	    	g2.fillRect(start.x, start.y, end.x+end.width-start.x, start.height);
	    }
	    
	    super.paintComponent(g);
	}
}

public class MainFrameCalendar extends JFrame implements ActionListener{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private JScrollPane scrollPane;
	private JComboBox<Month> coBoMonth;
	private JComboBox<String> coBoYear;
	private JButton btnPrev;
	private JButton btnNext;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					//Calendar.main(args);
					Calendar.fillTable(1,2024);
					MainFrameCalendar frame = new MainFrameCalendar();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainFrameCalendar() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 526, 354);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		table = new TableBackGroundPaint0(Calendar.data, Calendar.header);
		table.setBounds(66, 23, 304, 112);
		table.setRowHeight(143/table.getRowCount());
		DefaultTableCellRenderer myRenderer = new MyCellRenderer();
		table.setDefaultRenderer(Object.class, myRenderer);
		table.getTableHeader().setDefaultRenderer(new MyHeaderRenderer());
		scrollPane = new JScrollPane(table);
		scrollPane.setBounds(100, 57, 304, 171);
		contentPane.add(scrollPane);
		
		coBoMonth = new JComboBox();
		coBoMonth.addActionListener(this);
		coBoMonth.setModel(new DefaultComboBoxModel(Calendar.Month.values()));
		coBoMonth.setBounds(41, 11, 107, 22);
		contentPane.add(coBoMonth);
		
		coBoYear = new JComboBox();
		coBoYear.setBounds(351, 11, 107, 22);
		coBoYear.setEditable(true);
		
		for(int i=1900; i<=3000; i++) {
			coBoYear.addItem(Integer.toString(i));
		}
		coBoYear.setSelectedItem("2024");
		coBoYear.addActionListener(this);
		contentPane.add(coBoYear);
		
		btnPrev = new JButton("\u2190"); // ASCII-Code für den Pfeil zurück <--
		btnPrev.addActionListener(this);
		btnPrev.setBounds(41, 259, 89, 23);
		contentPane.add(btnPrev);
		
		btnNext = new JButton("\u2192"); // ASCII-Code für den Pfeil vor -->
		btnNext.addActionListener(this);
		btnNext.setBounds(369, 259, 89, 23);
		contentPane.add(btnNext);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == coBoMonth || e.getSource() == coBoYear) {
			Calendar.fillTable(coBoMonth.getSelectedIndex()+1, Integer.parseInt(coBoYear.getSelectedItem().toString()));
			table.setModel(new DefaultTableModel(
					Calendar.data, Calendar.header
			));
		}
		
		if(e.getSource() == btnPrev) {
			int idx = coBoMonth.getSelectedIndex();
			idx--;
			if(idx == -1) {
				idx = 11;
				int y = Integer.parseInt(coBoYear.getSelectedItem().toString());
				y--;
				coBoYear.setSelectedItem(Integer.toString(y));
			}
			
			coBoMonth.setSelectedIndex(idx);
		}
		
		if(e.getSource() == btnNext) {
			int idx = coBoMonth.getSelectedIndex();
			idx++;
			if(idx == 12) {
				idx = 0;
				int y = Integer.parseInt(coBoYear.getSelectedItem().toString());
				y++;
				coBoYear.setSelectedItem(Integer.toString(y));
			}
			
			coBoMonth.setSelectedIndex(idx);
		}
	}
}
