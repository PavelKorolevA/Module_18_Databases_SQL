SELECT b.Title, a.Name
FROM album b JOIN artist a ON a.ArtistId = b.ArtistId
ORDER BY b.AlbumId;
