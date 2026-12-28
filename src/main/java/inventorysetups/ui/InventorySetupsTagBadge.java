package inventorysetups.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;

import inventorysetups.InventorySetupsPlugin;
import inventorysetups.tags.InventorySetupTag;
import net.runelite.client.ui.FontManager;

public class InventorySetupsTagBadge extends JLabel
{
	static final int BADGE_WIDTH = 178;
	private static final int BADGE_HEIGHT = 18;
	private static final int BADGE_CORNER_ARC = 8;

	private static final Color COLOR_SLAYER = new Color(120, 50, 50);
	private static final Color COLOR_BOSS = new Color(140, 80, 20);
	private static final Color COLOR_RAID = new Color(95, 60, 130);
	private static final Color COLOR_ACTIVITY = new Color(40, 85, 130);
	private static final Color COLOR_SKILL = new Color(45, 105, 60);

	private InventorySetupsTagBadge(InventorySetupTag tag, InventorySetupsPlugin plugin)
	{
		super();
		setPreferredSize(new Dimension(BADGE_WIDTH, BADGE_HEIGHT));
		setFont(FontManager.getRunescapeSmallFont());
		setText(tag.getName());
		setToolTipText(tag.getLabel());
		setBackground(getTagBackgroundColor(tag));
		setIcon(InventorySetupsTagIcon.getIconForTag(tag, plugin));
	}

	// Override the paint to give rounded corners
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

	private static String buildTooltip(List<InventorySetupTag> tags)
	{
		StringBuilder b = new StringBuilder("<html>");
		for (InventorySetupTag tag : tags)
		{
			b.append(tag.getLabel());
			b.append("<br>");
		}
		return b.toString();
	}

	// Just an icon
	public static InventorySetupsTagBadge createCompactLabel(List<InventorySetupTag> tags, InventorySetupsPlugin plugin)
	{
		InventorySetupsTagBadge badge = new InventorySetupsTagBadge(tags.get(0), plugin);
		badge.setBorder(new EmptyBorder(1, 1, 1, 1));
		badge.setPreferredSize(null);
		badge.setText("");
		badge.setToolTipText(buildTooltip(tags));
		return badge;
	}

	// Icon and text
	public static InventorySetupsTagBadge createFullLabel(InventorySetupTag tag, InventorySetupsPlugin plugin)
	{
		InventorySetupsTagBadge badge = new InventorySetupsTagBadge(tag, plugin);
		badge.setBorder(new EmptyBorder(4, 4, 4, 4));
		return badge;
	}

	// Icon and text with a '+ N' and a list of all tags in the tooltip text
	public static InventorySetupsTagBadge createOverflowLabel(List<InventorySetupTag> tags, InventorySetupsPlugin plugin)
	{
		InventorySetupsTagBadge badge = createFullLabel(tags.get(0), plugin);
		if (tags.size() > 1)
		{
			badge.setText(badge.getText() + " + " + (tags.size() - 1));
		}
		badge.setToolTipText(buildTooltip(tags));
		return badge;
	}
}
