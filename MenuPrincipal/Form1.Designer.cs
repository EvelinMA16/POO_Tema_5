namespace MenuPrincipal
{
    partial class Form1
    {
        /// <summary>
        ///  Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        ///  Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        ///  Required method for Designer support - do not modify
        ///  the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            label2 = new Label();
            button6 = new Button();
            button7 = new Button();
            button8 = new Button();
            button9 = new Button();
            button1 = new Button();
            SuspendLayout();
            // 
            // label2
            // 
            label2.AutoSize = true;
            label2.Font = new Font("Stencil", 13.8F, FontStyle.Bold, GraphicsUnit.Point, 0);
            label2.Location = new Point(316, 22);
            label2.Name = "label2";
            label2.Size = new Size(169, 27);
            label2.TabIndex = 6;
            label2.Text = "Excepciones";
            // 
            // button6
            // 
            button6.BackColor = Color.LightGreen;
            button6.Location = new Point(51, 79);
            button6.Name = "button6";
            button6.Size = new Size(128, 74);
            button6.TabIndex = 7;
            button6.Text = "Texto";
            button6.UseVisualStyleBackColor = false;
            button6.Click += button6_Click;
            // 
            // button7
            // 
            button7.BackColor = Color.Moccasin;
            button7.Location = new Point(225, 123);
            button7.Name = "button7";
            button7.Size = new Size(145, 81);
            button7.TabIndex = 8;
            button7.Text = "Division";
            button7.UseVisualStyleBackColor = false;
            button7.Click += button7_Click;
            // 
            // button8
            // 
            button8.BackColor = Color.MediumSlateBlue;
            button8.Location = new Point(421, 192);
            button8.Name = "button8";
            button8.Size = new Size(145, 70);
            button8.TabIndex = 9;
            button8.Text = "Edad";
            button8.UseVisualStyleBackColor = false;
            button8.Click += button8_Click;
            // 
            // button9
            // 
            button9.BackColor = Color.Violet;
            button9.Location = new Point(590, 260);
            button9.Name = "button9";
            button9.Size = new Size(156, 76);
            button9.TabIndex = 10;
            button9.Text = "Archivo";
            button9.UseVisualStyleBackColor = false;
            button9.Click += button9_Click;
            // 
            // button1
            // 
            button1.BackColor = SystemColors.ControlLight;
            button1.Location = new Point(120, 289);
            button1.Name = "button1";
            button1.Size = new Size(148, 68);
            button1.TabIndex = 11;
            button1.Text = "Numero";
            button1.UseVisualStyleBackColor = false;
            button1.Click += button1_Click;
            // 
            // Form1
            // 
            AutoScaleDimensions = new SizeF(8F, 20F);
            AutoScaleMode = AutoScaleMode.Font;
            BackColor = SystemColors.InactiveCaption;
            ClientSize = new Size(800, 450);
            Controls.Add(button1);
            Controls.Add(button9);
            Controls.Add(button8);
            Controls.Add(button7);
            Controls.Add(button6);
            Controls.Add(label2);
            Name = "Form1";
            Text = "Form1";
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion
        private Label label2;
        private Button button6;
        private Button button7;
        private Button button8;
        private Button button9;
        private Button button1;
    }
}
