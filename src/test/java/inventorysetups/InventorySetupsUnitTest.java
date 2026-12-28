package inventorysetups;

import com.google.inject.Guice;
import com.google.inject.name.Named;
import com.google.inject.testing.fieldbinder.Bind;
import com.google.inject.testing.fieldbinder.BoundFieldModule;

import inventorysetups.serialization.InventorySetupSerializable;
import inventorysetups.tags.InventorySetupTag;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.gameval.ItemID;
import net.runelite.client.config.ChatColorConfig;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.config.RuneLiteConfig;
import net.runelite.client.game.ItemManager;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import net.runelite.client.plugins.PluginManager;
import net.runelite.client.plugins.banktags.BankTagsService;
import net.runelite.client.plugins.banktags.TagManager;
import net.runelite.client.plugins.banktags.tabs.LayoutManager;
import net.runelite.client.ui.ClientToolbar;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;

import static org.mockito.Mockito.when;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class InventorySetupsUnitTest
{
	@Mock
	@Bind
	private Client client;

	@Mock
	@Bind
	private ItemManager itemManager;

	@Mock
	@Bind
	private InventorySetupsConfig inventorySetupsConfig;

	@Mock
	@Bind
	private RuneLiteConfig runeLiteConfig;

	@Mock
	@Bind
	private PluginManager pluginManager;

	@Mock
	@Bind
	private ClientToolbar clientToolbar;

	@Mock
	@Bind
	private BankTagsService bankTagsService;

	@Mock
	@Bind
	private LayoutManager layoutManager;

	@Mock
	@Bind
	private TagManager tagManager;

	@Mock
	@Bind
	private ConfigManager configManager;

	@Inject
	private InventorySetupsPlugin inventorySetupsPlugin;

	@Mock
	@Bind
	private ChatColorConfig chatColorConfig;

	@Bind
	@Named("developerMode")
	private Boolean developerMode = false;

	@Before
	public void before()
	{
		Guice.createInjector(BoundFieldModule.of(this)).injectMembers(this);
		when(itemManager.canonicalize(ItemID.COAL)).thenReturn(ItemID.COAL);
	}

	@Test
	public void testInputText()
	{
		assertEquals(InventorySetupUtilities.parseTextInputAmount("1"), 1);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("0"), 1);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("1K"), 1000);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("10K"), 10000);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("1k"), 1000);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("1m"), 1000000);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("1M"), 1000000);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("1b"), 1000000000);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("1B"), 1000000000);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("10b"), 2147483647);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("10000M"), 2147483647);
		assertEquals(InventorySetupUtilities.parseTextInputAmount("102391273213291"), 2147483647);
	}

	private InventorySetup createEmptySetup()
	{
		List<InventorySetupsItem> inventory = new ArrayList<>(Collections.nCopies(28, InventorySetupsItem.getDummyItem()));
		List<InventorySetupsItem> equipment = new ArrayList<>(Collections.nCopies(13, InventorySetupsItem.getDummyItem()));
		List<InventorySetupsItem> runePouch = null;
		List<InventorySetupsItem> boltPouch = null;
		List<InventorySetupsItem> quiver = null;
		Map<Integer, InventorySetupsItem> addItems = new HashMap<>();
		return new InventorySetup(inventory, equipment, runePouch, boltPouch, quiver, addItems, "Test",
												"", inventorySetupsConfig.highlightColor(), false,
												inventorySetupsConfig.displayColor(), false, false, 0, false, -1, "", new ArrayList<>());
	}

	@Test
	public void testSetupContainsItem()
	{
		InventorySetup setup = createEmptySetup();
		inventorySetupsPlugin.startUp();
		assertFalse(inventorySetupsPlugin.setupContainsItem(setup, ItemID.COAL, true, true));
	}

	@Test
	public void testSetupLoadsTags()
	{
		InventorySetup setup = createEmptySetup();
		setup.setTagIds(new ArrayList<>(List.of(1049, 4008, 9999))); // Duke Sucellus, Cooking, unknown (important to preserve unknown tags through serialization)
		InventorySetupSerializable serial = InventorySetupSerializable.convertFromInventorySetup(setup);
		InventorySetup roundtrip = InventorySetupSerializable.convertToInventorySetup(serial);
		// Test the tags made it through the roundtrip serialization
		assertEquals(List.of(1049, 4008, 9999), roundtrip.getTagIds());
		// Test adding new ids to make sure the three objects don't share lists
		setup.getTagIds().add(10001);
		serial.getTg().add(10002);
		roundtrip.getTagIds().add(10003);
		assertEquals(List.of(1049, 4008, 9999, 10001), setup.getTagIds());
		assertEquals(List.of(1049, 4008, 9999, 10002), serial.getTg());
		assertEquals(List.of(1049, 4008, 9999, 10003), roundtrip.getTagIds());
	}

	@Test
	public void testSetupEmptyTags()
	{
		InventorySetup setup = createEmptySetup();
		setup.setTagIds(new ArrayList<>(List.of()));
		InventorySetupSerializable serial = InventorySetupSerializable.convertFromInventorySetup(setup);
		InventorySetup roundtrip = InventorySetupSerializable.convertToInventorySetup(serial);
		assertTrue(roundtrip.getTagIds() != null);
		assertNull(serial.getTg());
		assertTrue(roundtrip.getTagIds().isEmpty());
	}

	@Test
	public void testSetupNullTags()
	{
		InventorySetup setup = createEmptySetup();
		setup.setTagIds(null);
		InventorySetupSerializable serial = InventorySetupSerializable.convertFromInventorySetup(setup);
		InventorySetup roundtrip = InventorySetupSerializable.convertToInventorySetup(serial);
		assertTrue(roundtrip.getTagIds() != null);
		assertNull(serial.getTg());
		assertTrue(roundtrip.getTagIds().isEmpty());
	}

	@Test
	public void testTagConversion()
	{
		assertEquals(
			List.of(InventorySetupTag.SLAYER_ABYSSAL_DEMONS, InventorySetupTag.SLAYER_ABYSSAL_SIRE),
			InventorySetupTag.getTags(List.of(2, 99999, 601))
		);
	}

	@Test
	public void testTagSearch()
	{
		assertEquals(
			List.of(
				InventorySetupTag.SLAYER_ABYSSAL_DEMONS,
				InventorySetupTag.SLAYER_ABYSSAL_SIRE,
				InventorySetupTag.BOSS_ABYSSAL_SIRE
			),
			InventorySetupTag.findMatchingTags("aby")
		);
		assertEquals(
			List.of(
				InventorySetupTag.SLAYER_ABYSSAL_DEMONS,
				InventorySetupTag.SLAYER_ABYSSAL_SIRE,
				InventorySetupTag.BOSS_ABYSSAL_SIRE
			),
			InventorySetupTag.findMatchingTags(" ABY ")
		);
		assertEquals(
			List.of(
				InventorySetupTag.RAID_CHAMBERS_OF_XERIC,
				InventorySetupTag.RAID_THEATRE_OF_BLOOD,
				InventorySetupTag.RAID_TOMBS_OF_AMASCUT,
				InventorySetupTag.RAID_THE_FRACTURED_ARCHIVE),
			InventorySetupTag.findMatchingTags("raid")
		);
		assertEquals(
			List.of(InventorySetupTag.SLAYER_KRIL_TSUTSAROTH, InventorySetupTag.BOSS_KRIL_TSUTSAROTH),
			InventorySetupTag.findMatchingTags("kril")
		);
		assertEquals(
			List.of(InventorySetupTag.SLAYER_TZTOK_JAD, InventorySetupTag.BOSS_TZTOK_JAD),
			InventorySetupTag.findMatchingTags("jad")
		);
		assertEquals(
			List.of(InventorySetupTag.SLAYER_ABYSSAL_DEMONS, InventorySetupTag.SLAYER_ABYSSAL_SIRE),
			InventorySetupTag.findMatchingTags("slayer aby")
		);
		assertEquals(
			List.of(InventorySetupTag.SLAYER_LAVA_DRAGONS, InventorySetupTag.ACTIVITY_LAST_MAN_STANDING),
			InventorySetupTag.findMatchingTags("la").subList(0, 2) // Sublist because there will be 100+ results...
		);
		assertEquals(List.of(), InventorySetupTag.findMatchingTags("a"));
		assertEquals(List.of(), InventorySetupTag.findMatchingTags(""));
		// Hide all tags that are provided as an exclude list
		assertEquals(
			List.of(InventorySetupTag.SLAYER_ABYSSAL_SIRE, InventorySetupTag.BOSS_ABYSSAL_SIRE),
			InventorySetupTag.findMatchingTags("aby", List.of(InventorySetupTag.SLAYER_ABYSSAL_DEMONS))
		);
	}
}
