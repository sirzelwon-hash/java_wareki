import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Wareki extends JFrame {

	private static final long serialVersionUID = 1L;

	//メインの実行（実際にはここからの命令）
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() { //いざ実行する際にキューに内容を登録
			public void run() {
				try {
					Wareki frame = new Wareki(); //自分自身を実体化
					frame.setVisible(true); //見た目を存在させる
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	//コンストラクタ
	public Wareki() {
		//辞書データの読み込み
		Map<String, String> warekiMap = new HashMap<>(); //ディクショナリー型
		try(BufferedReader br = new BufferedReader(new FileReader("wareki.csv")))
		{
			String line; //読み込んだ文字列を格納
			while((line = br.readLine()) != null)
			{
				String[] data =line.split(","); //内容をカンマ基準で分割
				if(data.length == 2) //データが2個そろっていた場合
				{
					warekiMap.put(data[0].trim(),data[1].trim()); //trim→データを整備して空白や改行を無くす
				}
			}
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}

		//根本的なウィンドウ枠の設定
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //クローズした後はプログラムが完全に終了
		setBounds(100, 100, 365, 80); //ディプレイに対して左・上・幅・高さ
		JPanel contentPane = new JPanel(); //各オブジェクトを格納する土台の実体化
		//		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5)); //見えない縁（padding）※絶対座標において
		setContentPane(contentPane); //事前に設定した土台を正式にセットアップ
		contentPane.setLayout(null); //自動整列機能をOFFのままに明示

		//JTextFieldを追加したときに生成されたコード
		JTextField seirekiInput = new JTextField();
		seirekiInput.setBounds(45, 11, 125, 19); //土台の中での位置取り　左・上・幅・高さ
		seirekiInput.setHorizontalAlignment(SwingConstants.CENTER); //プロパティで触った部分の繁栄
		contentPane.add(seirekiInput); //設定した内容で土台にセッティング
		seirekiInput.setColumns(10); //大体何文字くらいの大きさにするか

		//JButtonを追加したときに生成されたコード
		JButton changeButton = new JButton("変換");
		changeButton.setBounds(182, 10, 70, 21); //土台の中での位置取り　左・上・幅・高さ
		contentPane.add(changeButton); //設定した内容で土台にセッティング

		//JLabelを追加したときに生成されたコード
		JLabel warekiLabel = new JLabel("和暦");
		warekiLabel.setBounds(244, 14, 93, 13);
		warekiLabel.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(warekiLabel);
		
		//変換ボタンをクリックしたときのイベント
		changeButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String input = seirekiInput.getText(); //テキストフィールドの値を取得
				String result = warekiMap.get(input); //↑の内容をキーにwarekiMapと照合して値を取得
				if(result != null) {
					warekiLabel.setText(result);
				}
				else {
					warekiLabel.setText("データが見つかりません");
				}
			}
		});

	}

}
