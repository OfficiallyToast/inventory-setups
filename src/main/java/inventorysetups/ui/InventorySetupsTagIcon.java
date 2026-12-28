package inventorysetups.ui;

import java.awt.image.BufferedImage;
import java.util.concurrent.ConcurrentHashMap;

import javax.swing.ImageIcon;
import javax.swing.SwingUtilities;

import inventorysetups.InventorySetupsPlugin;
import inventorysetups.tags.InventorySetupTag;
import net.runelite.client.util.ImageUtil;

/**
 * InventorySetupsTagIcon
 * Class that handles sprites for tags by lazily grabbing them from the SpriteManager asynchronously
 */
public class InventorySetupsTagIcon
{
	// Loaded asynchronously from the SpriteManager
	private static final ConcurrentHashMap<Integer, ImageIcon> SPRITE_ICONS = new ConcurrentHashMap<>();

	private static ImageIcon createSpriteIcon(Integer spriteId, InventorySetupsPlugin plugin)
	{
		if (SPRITE_ICONS.containsKey(spriteId)) return SPRITE_ICONS.get(spriteId);
		ImageIcon icon = new ImageIcon(new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB));
		SPRITE_ICONS.put(spriteId, icon);
		plugin.getSpriteManager().getSpriteAsync(spriteId, 0, image ->
		{
			SwingUtilities.invokeLater(() ->
			{
				BufferedImage resizedCanvas = ImageUtil.resizeCanvas(image, 25, 25);
				BufferedImage resizedImage = ImageUtil.resizeImage(resizedCanvas, 16, 16);
				icon.setImage(resizedImage);
				plugin.getPanel().repaint();
			});
		});
		return icon;
	}

	public static ImageIcon getIconForTag(InventorySetupTag tag, InventorySetupsPlugin plugin)
	{
		if (tag.getSpriteId() != -1)
		{
			return createSpriteIcon(tag.getSpriteId(), plugin);
		}
		else
		{
			return createSpriteIcon(tag.getCategory().getSpriteId(), plugin);
		}
	}
}
