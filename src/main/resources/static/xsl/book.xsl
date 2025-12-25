<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
                xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

    <xsl:output method="html" encoding="UTF-8"/>

    <xsl:template match="/">
        <html>
            <head><title>Book</title></head>
            <body>
                <p>
                    <a href="/api/books?format=xml">← Books</a> |
                    <a href="/api/authors?format=xml">Authors</a>
                </p>

                <h1>Book</h1>
                <ul>
                    <li><b>ID:</b> <xsl:value-of select="book/id"/></li>
                    <li><b>Title:</b> <xsl:value-of select="book/title"/></li>
                    <li><b>ISBN:</b> <xsl:value-of select="book/isbn"/></li>
                    <li><b>Year:</b> <xsl:value-of select="book/publishedYear"/></li>
                    <li>
                        <b>Author:</b>
                        <a href="/api/authors/{book/author/id}?format=xml">
                            <xsl:value-of select="book/author/name"/>
                        </a>
                    </li>
                </ul>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
