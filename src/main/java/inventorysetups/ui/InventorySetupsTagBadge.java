package inventorysetups.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;

import inventorysetups.tags.InventorySetupTag;
import net.runelite.client.game.SkillIconManager;
import net.runelite.client.ui.FontManager;
import net.runelite.client.util.ImageUtil;

public class InventorySetupsTagBadge extends JLabel
{
	private static final int BADGE_WIDTH = 178;
	private static final int BADGE_HEIGHT = 18;
	private static final int BADGE_CORNER_ARC = 8;

	private static final Color COLOR_SLAYER = new Color(120, 50, 50);
	private static final Color COLOR_BOSS = new Color(140, 80, 20);
	private static final Color COLOR_RAID = new Color(95, 60, 130);
	private static final Color COLOR_ACTIVITY = new Color(40, 85, 130);
	private static final Color COLOR_SKILL = new Color(45, 105, 60);

	private static final ImageIcon ICON_SLAYER = new ImageIcon(ImageUtil.loadImageResource(SkillIconManager.class, "/skill_icons_small/slayer.png"));
	private static final ImageIcon ICON_BOSS = new ImageIcon(ImageUtil.loadImageResource(SkillIconManager.class, "/skill_icons_small/combat.png"));
	private static final ImageIcon ICON_RAID = new ImageIcon(ImageUtil.loadImageResource(SkillIconManager.class, "/skill_icons_small/mining.png"));
	private static final ImageIcon ICON_ACTIVITY = new ImageIcon(ImageUtil.loadImageResource(SkillIconManager.class, "/skill_icons_small/fishing.png"));
	private static final ImageIcon ICON_SKILL = new ImageIcon(ImageUtil.loadImageResource(SkillIconManager.class, "/skill_icons_small/overall.png"));

	InventorySetupsTagBadge(InventorySetupTag tag)
	{
		super();
		setBorder(new EmptyBorder(4, 4, 4, 4));
		setPreferredSize(new Dimension(BADGE_WIDTH, BADGE_HEIGHT));
		setFont(FontManager.getRunescapeSmallFont());
		setText(tag.getName());
		setToolTipText(tag.getLabel());
		setBackground(getTagBackgroundColor(tag));
		setIcon(getTagIcon(tag));
	}

	@Override
	protected void paintComponent(Graphics g)
	{
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(getBackground());
		g2.fillRoundRect(0, 0, getWidth(), getHeight(), BADGE_CORNER_ARC, BADGE_CORNER_ARC);
		g2.dispose();
		super.paintComponent(g);
	}

	private static Color getTagBackgroundColor(InventorySetupTag tag)
	{
		switch (tag.getCategory())
		{
			case ACTIVITY:
				return COLOR_ACTIVITY;
			case BOSS:
				return COLOR_BOSS;
			case RAID:
				return COLOR_RAID;
			case SKILL:
				return COLOR_SKILL;
			case SLAYER:
			default:
				return COLOR_SLAYER;
		}
	}

	private static ImageIcon getTagIcon(InventorySetupTag tag)
	{
		switch (tag.getCategory())
		{
			case ACTIVITY:
				return ICON_ACTIVITY;
			case BOSS:
				return ICON_BOSS;
			case RAID:
				return ICON_RAID;
			case SKILL:
				return ICON_SKILL;
			case SLAYER:
			default:
				return ICON_SLAYER;
		}
	}
}
